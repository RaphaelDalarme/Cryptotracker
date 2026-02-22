package com.raphael.cryptotracker.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.raphael.cryptotracker.model.Moeda;
import com.raphael.cryptotracker.service.ConsultarApi;
import com.raphael.cryptotracker.service.ConversorDeDados;
import com.raphael.cryptotracker.service.GeradorDeArquivo;

public class main {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        ConsultarApi buscador = new ConsultarApi();
        ConversorDeDados conversor = new ConversorDeDados();
        GeradorDeArquivo gerador = new GeradorDeArquivo();
        List<Moeda> historicoDeSessao = new ArrayList<>();

        System.out.println("---------------------------------");
        System.out.println("BEM-VINDO AO CRYPTO TRACKER");
        System.out.println("---------------------------------");

        System.out.println("Digite o seu nome: ");

        String nomeDoUsuario = leitor.nextLine();

        System.out.println("Olá, " + nomeDoUsuario);

        boolean continuar = true;

        while(continuar) {

            System.out.println("Digite aqui " + nomeDoUsuario + " o quanto você planeja investir: ");

            double valor = leitor.nextDouble();

            leitor.nextLine();

            System.out.println(nomeDoUsuario + ", será uma honra investir seus: " + "R$" + valor);

            System.out.println("Digite o nome da moeda que você deseja investir (ex: bitcoin): ");

            String nomeDaMoeda = leitor.nextLine().toLowerCase();

            System.out.println("Certo, " + nomeDoUsuario + " iremos já trazer as informações da " + nomeDaMoeda);

            try {
                String jsonBruto = buscador.buscarPreço(nomeDaMoeda);

                double precoAtual = conversor.extrairPreco(jsonBruto, nomeDaMoeda);

                System.out.println("\n-----Resultado-----");
                System.out.println("O preço atual de " + nomeDaMoeda + " é de R$" + precoAtual);

                double quantidadeDeToken = valor / precoAtual;

                System.out.println("------------------");
                System.out.printf("Com R$ %.2f você consegue comprar %.8f tokens de %s%n", valor, quantidadeDeToken, nomeDaMoeda);

                gerador.salvarConsultas(nomeDoUsuario, nomeDaMoeda, quantidadeDeToken);

                Moeda moedaConsulta = new Moeda(nomeDaMoeda, "Simbolo", precoAtual, quantidadeDeToken);

                historicoDeSessao.add(moedaConsulta);

            } catch (Exception e) {
                System.out.println("Erro: Não foi possivel encontrar a moeda: " + nomeDaMoeda + " Verifique a ortografia");
            }


            System.out.println("\n" + nomeDoUsuario + ", você deseja investir ou consultar de novo? (S/N)");
            String resposta = leitor.nextLine().toUpperCase();

            if (resposta.equals("N")) {
                continuar = false;
                System.out.println("Entendido! Encerrando o sistema...");
            }

        }

        System.out.println("=====RESUMO DA SESSÃO=====");
        if (historicoDeSessao.isEmpty()){
            System.out.println("Nenhuma consulta foi realizada.");
        } else {
            for(Moeda m : historicoDeSessao){
                System.out.printf("Moeda: %-10s | Preço: R$ %10.2f | Tokens: %.8f%n", m.getNome(), m.getPrecoEmReais(), m.getQuantidadeDeTokens());
            }
        }
        System.out.println("====================");

        leitor.close();

        System.out.println("Sistema finalizado");
    }

}
