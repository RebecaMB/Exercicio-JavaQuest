package Questao02;

public class Main2 {
    public static void main(String[] args) {

        ContaCorrente contaCorrente = new ContaCorrente(
                1001,
                "João Silva",
                2500.00,
                1000.00
        );

        ContaPoupanca contaPoupanca = new ContaPoupanca(
                2001,
                "Maria Souza",
                5000.00,
                0.5
        );

        // Alterando dados através dos setters
        contaCorrente.setSaldo(3000.00);
        contaCorrente.setLimite(1500.00);

        contaPoupanca.setSaldo(5500.00);
        contaPoupanca.setRendimento(0.7);

        System.out.println(contaCorrente);
        System.out.println();

        System.out.println(contaPoupanca);
    }
}
