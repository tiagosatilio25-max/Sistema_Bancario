package Model;

public class ContaPoupanca extends Conta {
    private double reajusteMensal;

    public ContaPoupanca(int numero, double reajusteMensal) {
        super(numero);
        this.reajusteMensal = reajusteMensal;

    }

    public void calcularRendimento() {
        saldo += saldo * reajusteMensal;
    }
}


