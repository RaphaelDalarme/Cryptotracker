package com.raphael.cryptotracker.model;

public class Moeda {
    private String nome;
    private String simbolo;
    private double precoEmReais;
    private double quantidadeDeTokens;

    public Moeda(String nome, String simbolo, double precoEmReais, double quantidadeDeTokens) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.precoEmReais = precoEmReais;
        this.quantidadeDeTokens = quantidadeDeTokens ;
    }

    public void setPrecoEmReais(double precoEmReais) {
        this.precoEmReais = precoEmReais;
    }

    public double getQuantidadeDeTokens() {
        return quantidadeDeTokens;
    }

    public void setQuantidadeDeTokens(double quantidadeDeTokens) {
        this.quantidadeDeTokens = quantidadeDeTokens;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public double getPrecoEmReais() {
        return precoEmReais;
    }

}
