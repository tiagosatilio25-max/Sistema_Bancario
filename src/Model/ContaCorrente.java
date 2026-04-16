package Model;

public class ContaCorrente extends Conta {
    private double limite = 0;
    private  double jurosChequeEspecial = 0;

    public ContaCorrente(int numero, double limite, double jurosChequeEspecial){
        super(numero);
        this.limite = limite;
        this.jurosChequeEspecial = jurosChequeEspecial;
    }
    @Override
    public boolean sacar(double valor){
        if (valor > 0 && (saldo + limite) >= valor){
            saldo -= valor;
            return true;
        }
        return false;
    }
    public void calcularJuros(double taxa){
        if (saldo < 0){
            saldo += saldo * taxa;
        }
    }
    @Override
    public String consultarSaldo(){
        return  "Saldo: R$ " + saldo + "| Limite: R$" + limite;
    }

}
