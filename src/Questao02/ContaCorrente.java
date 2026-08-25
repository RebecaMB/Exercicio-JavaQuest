package Questao02;

public class ContaCorrente extends Conta {
    private double limite;

    public ContaCorrente(int numeroConta, String titular, double saldo, double limite) {
        super(numeroConta, titular, saldo);
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public String toString() {
        return "=== CONTA CORRENTE ===" +
                "\nNúmero da conta: " + getNumeroConta() +
                "\nTitular: " + getTitular() +
                "\nSaldo: R$ " + getSaldo() +
                "\nLimite: R$ " + limite;
    }
}

