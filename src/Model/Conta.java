package Model;

public class Conta {
    protected double saldo;
    private int numero;

    public Conta(){

    }

    public Conta(int numero) {
        this.numero = numero;
        this.saldo = 0;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }

    }

    public boolean sacar(double valor) {
        if (valor > 00 && saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    public void transferir(double valor, Conta destino){
        if (sacar(valor)){
            destino.depositar(valor);
        }

    }
    public String consultarSaldo(){
        return " O saldo da sua conta é: " + saldo + "R$";
    }
}
