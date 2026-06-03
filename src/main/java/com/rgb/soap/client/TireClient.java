package com.rgb.soap.client;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

/**
 * Cliente SOAP que llama al TireWebService usando HTTP directo.
 *
 * ¿Cómo funciona?
 *   1. Construimos manualmente el XML de la petición SOAP (Envelope + Header + Body)
 *   2. Lo enviamos por HTTP POST al servidor
 *   3. Leemos la respuesta XML
 *
 * En un proyecto real usarías wsimport para generar las clases cliente:
 *   wsimport -keep -s src/main/java http://localhost:9090/ws/tires?wsdl
 * Y llamarías a los métodos como si fueran Java normal.
 * Aquí lo hacemos manual para que se vea exactamente qué XML se envía.
 */
public class TireClient {

    // URL del servicio SOAP
    private static final String URL_SERVICIO = "http://localhost:9090/ws/tires";

    // Namespace del servicio (aparece en el WSDL)
    private static final String NS = "http://service.soap.rgb.com/";

    // ApiKey que requiere nuestro SecurityHandler
    private static final String API_KEY = "12345";

    public static void main(String[] args) throws Exception {

        System.out.println("==========================================");
        System.out.println("  CLIENTE SOAP - Pruebas del TireService  ");
        System.out.println("==========================================\n");

        // ---------------------------------------------------------------
        // PRUEBA 1: GET ALL (con ApiKey correcta) → debe funcionar
        // ---------------------------------------------------------------
        System.out.println("--- PRUEBA 1: getTires CON ApiKey ---");
        String respuesta = llamarSoap(buildGetTires(API_KEY));
        System.out.println("Respuesta: " + respuesta);
        System.out.println();

        // ---------------------------------------------------------------
        // PRUEBA 2: GET ALL (sin ApiKey) → debe ser bloqueado
        // ---------------------------------------------------------------
        System.out.println("--- PRUEBA 2: getTires SIN ApiKey ---");
        String respuestaSinKey = llamarSoap(buildGetTires("CLAVE_INCORRECTA"));
        System.out.println("Respuesta: " + respuestaSinKey);
        System.out.println();

        // ---------------------------------------------------------------
        // PRUEBA 3: ADD - Crear un neumático nuevo
        // ---------------------------------------------------------------
        System.out.println("--- PRUEBA 3: addTire ---");
        String addResp = llamarSoap(buildAddTire("Continental", "SportContact 7"));
        System.out.println("Respuesta: " + addResp);
        System.out.println();

        // ---------------------------------------------------------------
        // PRUEBA 4: UPDATE - Modificar el neumático con id=1
        // ---------------------------------------------------------------
        System.out.println("--- PRUEBA 4: updateTire (id=2) ---");
        String updateResp = llamarSoap(buildUpdateTire(2, "Michelin", "Pilot Sport 5"));
        System.out.println("Respuesta: " + updateResp);
        System.out.println();

        // ---------------------------------------------------------------
        // PRUEBA 5: DELETE - Borrar el neumático con id=1
        // ---------------------------------------------------------------
        System.out.println("--- PRUEBA 5: deleteTire (id=5) ---");
        String deleteResp = llamarSoap(buildDeleteTire(5));
        System.out.println("Respuesta: " + deleteResp);
    }

    // ===================================================================
    // MÉTODO QUE ENVÍA LA PETICIÓN SOAP POR HTTP
    // ===================================================================

    /**
     * Envía un XML SOAP al servidor y devuelve la respuesta como String.
     * Usa HttpURLConnection (HTTP básico de Java, sin librerías extra).
     */
    private static String llamarSoap(String xmlBody) {
        try {
            // Abrimos conexión HTTP con el servidor SOAP
            HttpURLConnection conn = (HttpURLConnection) new URL(URL_SERVICIO).openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "text/xml; charset=UTF-8");
            conn.setDoOutput(true);

            // Enviamos el XML de la petición
            try (OutputStream os = conn.getOutputStream()) {
                os.write(xmlBody.getBytes("UTF-8"));
            }

            // Leemos la respuesta
            int status = conn.getResponseCode();
            if (status == 200) {
                try (Scanner sc = new Scanner(conn.getInputStream(), "UTF-8")) {
                    return sc.useDelimiter("\\A").hasNext() ? sc.next() : "(respuesta vacía)";
                }
            } else {
                return "HTTP " + status + " - Petición bloqueada o error del servidor";
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // ===================================================================
    // CONSTRUCTORES DE XML SOAP POR OPERACIÓN
    // ===================================================================

    /** XML SOAP para la operación getTires */
    private static String buildGetTires(String apiKey) {
        return "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tns=\"" + NS + "\">" +
               "  <soapenv:Header><sec:ApiKey xmlns:sec=\"http://security.soap.rgb.com/\">" + apiKey + "</sec:ApiKey></soapenv:Header>" +
               "  <soapenv:Body><tns:getTires/></soapenv:Body>" +
               "</soapenv:Envelope>";
    }

    /** XML SOAP para la operación addTire */
    private static String buildAddTire(String brand, String model) {
        return "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tns=\"" + NS + "\">" +
               "  <soapenv:Header><sec:ApiKey xmlns:sec=\"http://security.soap.rgb.com/\">" + API_KEY + "</sec:ApiKey></soapenv:Header>" +
               "  <soapenv:Body>" +
               "    <tns:addTire><brand>" + brand + "</brand><model>" + model + "</model></tns:addTire>" +
               "  </soapenv:Body>" +
               "</soapenv:Envelope>";
    }

    /** XML SOAP para la operación updateTire */
    private static String buildUpdateTire(int id, String brand, String model) {
        return "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tns=\"" + NS + "\">" +
               "  <soapenv:Header><sec:ApiKey xmlns:sec=\"http://security.soap.rgb.com/\">" + API_KEY + "</sec:ApiKey></soapenv:Header>" +
               "  <soapenv:Body>" +
               "    <tns:updateTire><id>" + id + "</id><brand>" + brand + "</brand><model>" + model + "</model></tns:updateTire>" +
               "  </soapenv:Body>" +
               "</soapenv:Envelope>";
    }

    /** XML SOAP para la operación deleteTire */
    private static String buildDeleteTire(int id) {
        return "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tns=\"" + NS + "\">" +
               "  <soapenv:Header><sec:ApiKey xmlns:sec=\"http://security.soap.rgb.com/\">" + API_KEY + "</sec:ApiKey></soapenv:Header>" +
               "  <soapenv:Body>" +
               "    <tns:deleteTire><id>" + id + "</id></tns:deleteTire>" +
               "  </soapenv:Body>" +
               "</soapenv:Envelope>";
    }
}
