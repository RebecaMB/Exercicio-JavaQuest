package Questao03;

public class Main3 {
    public static void main(String[] args) {

        FinanciamentoVeiculo financiamento =
                new FinanciamentoVeiculo(
                        "Carlos Oliveira",
                        80000.00,
                        20000.00,
                        48,
                        12.0
                );

        // Alterando alguns dados através dos setters
        financiamento.setEntrada(25000.00);
        financiamento.setTaxaJurosAnual(10.0);

        System.out.println(financiamento);

        System.out.println(
                "\nValor total a pagar: R$ " +
                        financiamento.calcularValorFinanciado()
        );
    }
}
