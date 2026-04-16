import Model.ContaCorrente;
import Model.ContaPoupanca;

public class Principal {
    public static void main(String[] args) {


        ContaCorrente cc = new ContaCorrente(1, 500, 0.1);
        ContaPoupanca cp = new ContaPoupanca(2, 0.05);


        System.out.println("=== CONTA CORRENTE ===");

        cc.depositar(1000);
        System.out.println(cc.consultarSaldo());

        cc.sacar(1200);
        System.out.println(cc.consultarSaldo());

        cc.calcularJuros(0.1);
        System.out.println(cc.consultarSaldo());

        System.out.println("\n=== CONTA POUPANÇA ===");

        cp.depositar(1000);
        System.out.println(cp.consultarSaldo());

        cp.calcularRendimento();
        System.out.println("Saldo: " + cp.consultarSaldo());


        System.out.println("\n=== TRANSFERÊNCIA ===");

        cc.transferir(200, cp);

        System.out.println("Conta Corrente:");
        System.out.println(cc.consultarSaldo());

        System.out.println("Conta Poupança:");
        System.out.println(cp.consultarSaldo());
    }
}