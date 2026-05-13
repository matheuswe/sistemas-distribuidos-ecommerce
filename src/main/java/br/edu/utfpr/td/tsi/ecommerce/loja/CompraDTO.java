package br.edu.utfpr.td.tsi.ecommerce.loja;

public class CompraDTO {
    private String idProduto;
    private String cepEntrega;
    private String dadosPagamento;

    // Getters e Setters
    public String getIdProduto() { return idProduto; }
    public void setIdProduto(String idProduto) { this.idProduto = idProduto; }

    public String getCepEntrega() { return cepEntrega; }
    public void setCepEntrega(String cepEntrega) { this.cepEntrega = cepEntrega; }

    public String getDadosPagamento() { return dadosPagamento; }
    public void setDadosPagamento(String dadosPagamento) { this.dadosPagamento = dadosPagamento; }
}