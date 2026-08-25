package Questao02;

public class ContaPoupanca extends Conta {
    private double rendimento;

    public ContaPoupanca(int numeroConta, String titular, double saldo, double rendimento) {
        super(numeroConta, titular, saldo);
        this.rendimento = rendimento;
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        this.rendimento = rendimento;
    }

    @Override
    public String toString() {
        return "=== CONTA POUPANÇA ===" +
                "\nNúmero da conta: " + getNumeroConta() +
                "\nTitular: " + getTitular() +
                "\nSaldo: R$ " + getSaldo() +
                "\nRendimento: " + rendimento + "%";
    }
}
