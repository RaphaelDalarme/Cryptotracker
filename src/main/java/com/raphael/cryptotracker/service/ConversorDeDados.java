package com.raphael.cryptotracker.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConversorDeDados {

    public double extrairPreco(String json, String nomeDaMoeda) {

        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

        double preco = jsonObject.getAsJsonObject(nomeDaMoeda).get("brl").getAsDouble();

        return preco;
    }
}