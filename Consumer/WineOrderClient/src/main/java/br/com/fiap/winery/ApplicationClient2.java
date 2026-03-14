package br.com.fiap.winery;

import br.com.fiap.winery.stubclasses.WineStockService;
import br.com.fiap.winery.stubclasses.WineWarningService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;

public class ApplicationClient2 {
    static void main() throws MalformedURLException {
        final String WSOL = "http://localhost:8085/WineStockService?wsdl";
        final String TARGET = "http://winery.fiap.com.br/";
        final String NAME = "WineStockServiceImplementationService";

        URL url = new URL(WSOL);
        QName qname = new QName(TARGET,NAME);
        Service service = Service.create(url,qname);

        WineStockService wineStockService = service.getPort(WineStockService.class);
        String order = wineStockService.placeOrder("2 - Chardonnay (branco)",1);
        System.out.println(order);

        final String WSOL2 = "http://localhost:8086/WineWarningService?wsdl";
        final String TARGET2 = "http://winery.fiap.com.br/";
        final String NAME2 = "WineWarningServiceImplementationService";

        URL url2 = new URL(WSOL2);
        QName qname2 = new QName(TARGET2,NAME2);
        Service service2 = Service.create(url2,qname2);

        WineWarningService wineWarningService = service2.getPort(WineWarningService.class);
        String warn = wineWarningService.sendWarn();
        System.out.println(warn);


    }
}