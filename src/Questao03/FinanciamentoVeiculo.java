package Questao03;

public class FinanciamentoVeiculo extends Financiamento {
    private double taxaJurosAnual;

    public FinanciamentoVeiculo(String nomeCliente, double valorVeiculo,
                                double entrada, int quantidadeParcelas,
                                double taxaJurosAnual) {

        super(nomeCliente, valorVeiculo, entrada, quantidadeParcelas);
        this.taxaJurosAnual = taxaJurosAnual;
    }

    public double getTaxaJurosAnual() {
        return taxaJurosAnual;
    }

    public void setTaxaJurosAnual(double taxaJurosAnual) {
        this.taxaJurosAnual = taxaJurosAnual;
    }

    public double calcularValorFinanciado() {
        double valorFinanciado = getValorVeiculo() - getEntrada();

        return valorFinanciado +
                (valorFinanciado * taxaJurosAnual / 100);
    }

    @Override
    public String toString() {
        return "=== FINANCIAMENTO DE VEÍCULO ===" +
                "\nCliente: " + getNomeCliente() +
                "\nValor do veículo: R$ " + getValorVeiculo() +
                "\nEntrada: R$ " + getEntrada() +
                "\nQuantidade de parcelas: " + getQuantidadeParcelas() +
                "\nTaxa de juros anual: " + taxaJurosAnual + "%" +
                "\nValor total financiado: R$ " + calcularValorFinanciado();
    }
}