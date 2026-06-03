package com.rgb.soap;

import com.rgb.soap.service.TireWebService;
import jakarta.xml.ws.Endpoint;

public class SoapServer {
    public static void main(String[] args) {
        // Puerto 9090 para no chocar con GlassFish (8085) ni Spring Boot (8081)
        String url = "http://localhost:9090/ws/tires";
        
        System.out.println("Iniciando servidor SOAP en: " + url);
        
        // Magia de JAX-WS: levanta un servidor HTTP incrustado sin necesidad de Tomcat/Glassfish
        Endpoint.publish(url, new TireWebService());
        
        System.out.println("¡Servidor SOAP levantado y esperando peticiones!");
        System.out.println("Tu WSDL está disponible en: " + url + "?wsdl");
        System.out.println("Manten la terminal abierta. Presiona Ctrl+C para detenerlo.");
    }
}
