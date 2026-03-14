package br.com.fiap.winery;

import jakarta.xml.ws.Endpoint;

public class Loader {
    static void main() {
        WineStockServiceImplementation wineStock = new WineStockServiceImplementation();
        WineWarningServiceImplementation wineWarning = new WineWarningServiceImplementation();
        Endpoint.publish("http://localhost:8085/WineStockService",wineStock);
        Endpoint.publish("http://localhost:8086/WineWarningService",wineWarning);
        System.out.println("Serviços publicados!");

    }
}