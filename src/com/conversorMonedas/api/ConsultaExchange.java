package com.conversorMonedas.api;

import com.conversorMonedas.modelos.ValorConversion;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaExchange {
    private String moneda1;
    private String moneda2;

    public String getMoneda1() {
        return moneda1;
    }

    public String getMoneda2() {
        return moneda2;
    }

    public double buscaCotizacion(int valor){

        Gson gson = new Gson();

        switch (valor){
            case 1:
                this.moneda1 = "ARS";
                this.moneda2 = "USD";
                break;
            case 2:
                this.moneda1 = "USD";
                this.moneda2 = "ARS";
                break;
            case 3:
                this.moneda1 = "ARS";
                this.moneda2 = "EUR";
                break;
            case 4:
                this.moneda1 = "EUR";
                this.moneda2 = "ARS";
                break;
            case 5:
                this.moneda1 = "ARS";
                this.moneda2 = "BRL";
                break;
            case 6:
                this.moneda1 = "BRL";
                this.moneda2 = "ARS";
                break;
            default:
                return 0;

        }

        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/[YOUR_API_KEY]/pair/" + this.moneda1 + "/" + this.moneda2);

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(direccion)
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            String json = response.body();

            ValorConversion valorConversion = gson.fromJson(json, ValorConversion.class);
            return valorConversion.conversion_rate();
        } catch (Exception e) {
            System.err.println("Error al consultar la API: " + e.getMessage());
            return 0;
        }
    }
}

