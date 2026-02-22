package com.raphael.cryptotracker.service;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorDeArquivo {
    public void salvarConsultas(String nomeUsuario, String moeda, double preco) throws IOException{
        FileWriter escrita = new FileWriter("historico.txt", true);
        escrita.write("Usuário: " + nomeUsuario + " | Moeda: " + moeda + " Preço: R$" + preco + "\n");
        escrita.close();
    }
}
