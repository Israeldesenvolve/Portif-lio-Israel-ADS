/*
 * Autor: Israel Monteiro
 * Universidade: PUC-PR
 * Curso: Análise e Desenvolvimento de Sistemas
 * Classe: Financiamento.java
 * Descrição: Classe base para simulação de financiamentos, pronta para serialização e leitura/gravação em arquivo texto.
 */

package modelo;

import java.io.Serializable;

/**
 * Classe que representa um financiamento genérico.
 * Pronta para ser estendida por classes especializadas (ex: Apartamento, Casa).
 */
public class Financiamento implements Serializable {
    private static final long serialVersionUID = 1L;

    private double valorImovel;
    private double taxaJurosAnual;
    private int prazoFinanciamento;

    /**
     * Construtor do financiamento.
     * @param valorImovel Valor do imóvel financiado.
     * @param taxaJurosAnual Taxa de juros anual (ex: 0.08 para 8%).
     * @param prazoFinanciamento Prazo em anos.
     */
    public Financiamento(double valorImovel, double taxaJurosAnual, int prazoFinanciamento) {
        this.valorImovel = valorImovel;
        this.taxaJurosAnual = taxaJurosAnual;
        this.prazoFinanciamento = prazoFinanciamento;
    }

    public double getValorImovel() {
        return valorImovel;
    }

    public double getTaxaJurosAnual() {
        return taxaJurosAnual;
    }

    public int getPrazoFinanciamento() {
        return prazoFinanciamento;
    }

    /**
     * Calcula o pagamento mensal usando a fórmula de amortização.
     * @return Valor da parcela mensal.
     */
    public double pagamentoMensal() {
        double taxaMensal = taxaJurosAnual / 12;
        int meses = prazoFinanciamento * 12;
        if (taxaMensal == 0) {
            return valorImovel / meses;
        }
        return (valorImovel * taxaMensal) / (1 - Math.pow(1 + taxaMensal, -meses));
    }

    /**
     * Calcula o pagamento total ao final do financiamento.
     * @return Valor total pago.
     */
    public double pagamentoTotal() {
        return pagamentoMensal() * prazoFinanciamento * 12;
    }

    /**
     * Retorna uma representação em texto dos dados do financiamento.
     * Pode ser sobrescrito por subclasses para incluir atributos específicos.
     */
    @Override
    public String toString() {
        return valorImovel + ";" + taxaJurosAnual + ";" + prazoFinanciamento;
    }

    /**
     * Cria um objeto Financiamento a partir de uma linha de texto.
     * Pode ser sobrescrito por subclasses para incluir atributos específicos.
     * @param linha Linha do arquivo texto.
     * @return Objeto Financiamento.
     */
    public static Financiamento fromString(String linha) {
        String[] partes = linha.split(";");
        double valorImovel = Double.parseDouble(partes[0]);
        double taxaJurosAnual = Double.parseDouble(partes[1]);
        int prazoFinanciamento = Integer.parseInt(partes[2]);
        return new Financiamento(valorImovel, taxaJurosAnual, prazoFinanciamento);
    }
}