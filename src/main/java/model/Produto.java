package model;

import java.util.Date;

public class Produto {
    private String nome;
    private String categoria;
    private int quantidade;
    private Date dataValidade;

    public Produto(String nome, String categoria, int quantidade, Date dataValidade) {
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.dataValidade = dataValidade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public Date getDataValidade() { return dataValidade; }
    public void setDataValidade(Date dataValidade) { this.dataValidade = dataValidade; }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", categoria='" + categoria + '\'' +
                ", quantidade=" + quantidade +
                ", dataValidade=" + dataValidade +
                '}';
    }
}