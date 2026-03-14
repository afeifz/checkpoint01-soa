package br.com.fiap.winery;

import br.com.fiap.winery.stubclasses.WineStockService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;

public class ApplicationClient1 {
    static void main() throws MalformedURLException {
        final String WSOL = "http://localhost:8085/WineStockService?wsdl";
        final String TARGET = "http://winery.fiap.com.br/";
        final String NAME = "WineStockServiceImplementationService";

        URL url = new URL(WSOL);
        QName qname = new QName(TARGET,NAME);
        Service service = Service.create(url,qname);

        WineStockService wineStockService = service.getPort(WineStockService.class);
        String menu = wineStockService.getMenu();
        System.out.println(menu);



    }
}