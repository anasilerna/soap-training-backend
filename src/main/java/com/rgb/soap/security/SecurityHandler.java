package com.rgb.soap.security;

import jakarta.xml.soap.Node;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.ws.handler.MessageContext;
import jakarta.xml.ws.handler.soap.SOAPHandler;
import jakarta.xml.ws.handler.soap.SOAPMessageContext;

import javax.xml.namespace.QName;
import java.util.Set;
import java.util.logging.Logger;

/**
 *  Este Handler intercepta cada petición SOAP antes de que llegue a tu servicio CRUD.
 * Busca una etiqueta llamada <ApiKey> en la cabecera (Header) del XML.
 * Si no está o no es "12345", bloquea la petición.
 */
public class SecurityHandler implements SOAPHandler<SOAPMessageContext> {

    private static final Logger LOG = Logger.getLogger(SecurityHandler.class.getName());
    private static final String SECRET_API_KEY = System.getenv().getOrDefault("SOAP_API_KEY", "CHANGE_ME");

    @Override
    public boolean handleMessage(SOAPMessageContext context) {
        // Obtenemos si el mensaje es de entrada o salida
        Boolean isOutbound = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);

        // Solo nos interesa revisar cuando el mensaje ENTRA al servidor (petición del cliente)
        if (!isOutbound) {
            try {
                SOAPMessage soapMsg = context.getMessage();
                SOAPHeader soapHeader = soapMsg.getSOAPHeader();

                // Si no hay cabecera en absoluto, rechazamos
                if (soapHeader == null) {
                    LOG.warning("Petición bloqueada: No hay cabecera (Header) en el mensaje SOAP.");
                    return false; // Retornar false bloquea la petición
                }

                // Buscamos la etiqueta <ApiKey> dentro de la cabecera.
                // Usamos getElementsByTagNameNS("*", "ApiKey") para encontrarla
                // independientemente del namespace que use el cliente (con o sin prefijo).
                var apiKeyElements = soapHeader.getElementsByTagNameNS("*", "ApiKey");
                
                if (apiKeyElements.getLength() > 0) {
                    Node apiKeyNode = (Node) apiKeyElements.item(0);
                    String apiKeyValue = apiKeyNode.getTextContent();
                    
                    if (SECRET_API_KEY.equals(apiKeyValue)) {
                        LOG.info("Petición aceptada: ApiKey correcta.");
                        return true;
                    }
                }

                // Si llegamos aquí, la key no está o es incorrecta
                LOG.warning("Petición bloqueada: ApiKey incorrecta o no encontrada.");
                return false;

            } catch (SOAPException e) {
                System.out.println("Error procesando la seguridad: " + e.getMessage());
                return false;
            }
        }
        
        // Si es un mensaje de salida (nuestra respuesta), lo dejamos pasar tal cual
        return true;
    }

    @Override
    public boolean handleFault(SOAPMessageContext context) {
        return true;
    }

    @Override
    public void close(MessageContext context) {
    }

    @Override
    public Set<QName> getHeaders() {
        return null;
    }
}


// Cliente SOAP con wsimport
// Comparación SOAP vs REST documentada
// Interpretación del WSDL
