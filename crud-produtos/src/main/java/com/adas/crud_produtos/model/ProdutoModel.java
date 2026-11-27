package com.adas.crud_produtos.model;

public class ProdutoModel {
    private Long id;
    private String nome;
    private double preco;
    private String categoria;
    private boolean ativo;

    public ProdutoModel() {
    }

    public ProdutoModel(boolean ativo, String categoria, double preco, String nome, Long id) {
        this.ativo = ativo;
        this.categoria = categoria;
        this.preco = preco;
        this.nome = nome;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
