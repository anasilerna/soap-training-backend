package com.rgb.soap.doc;

/*
 * =============================================================================
 * COMANDOS PARA LA DEMO CON EL PROFE
 * =============================================================================
 *
 * PASO 1 — Arrancar el servidor SOAP (Terminal 1, mantener abierta)
 * -----------------------------------------------------------------
 *   cd /home/anas/NetBeansProjects/soap-training-backend
 *   mvn compile exec:java -Dexec.mainClass="com.rgb.soap.SoapServer"
 *
 *   Esperar hasta ver:
 *     ¡Servidor SOAP levantado y esperando peticiones!
 *     Tu WSDL está disponible en: http://localhost:9090/ws/tires?wsdl
 *
 *
 * PASO 2 — Ver el WSDL en el navegador
 * -------------------------------------
 *   Abrir Firefox y entrar en:
 *     http://localhost:9090/ws/tires?wsdl
 *
 *   Explicar las secciones del WSDL:
 *
 *   <types>     → Tus clases Java convertidas a XML.
 *                 "Aquí está la clase Tire con sus campos: id, brand, model."
 *
 *   <message>   → Los sobres de correo. Uno de ida y uno de vuelta por operación.
 *                 "Para addTire hay un mensaje con lo que mandas (brand, model)
 *                  y otro con lo que te responden (texto de confirmación)."
 *
 *   <portType>  → El índice del servicio. La lista de todo lo que puede hacer.
 *                 "Aquí están los 5 métodos: getTires, getTireById, addTire,
 *                  updateTire, deleteTire."
 *
 *   <binding>   → Cómo viajan los datos por la red.
 *                 "Usa HTTP y formato SOAP document/literal."
 *
 *   <service>   → La dirección del servidor.
 *                 "La URL: localhost:9090/ws/tires. Esto es lo que necesita
 *                  el cliente para conectarse."
 *
 *
 * PASO 3 — Ejecutar el cliente SOAP (Terminal 2)
 * -----------------------------------------------
 *   cd /home/anas/NetBeansProjects/soap-training-backend
 *   mvn compile exec:java -Dexec.mainClass="com.rgb.soap.client.TireClient"
 *
 *   Resultado esperado:
 *     PRUEBA 1: getTires CON ApiKey     → devuelve neumáticos de la BD ✅
 *     PRUEBA 2: getTires SIN ApiKey     → bloqueada por SecurityHandler ✅
 *     PRUEBA 3: addTire                 → inserta en PostgreSQL ✅
 *     PRUEBA 4: updateTire (id=2)       → actualiza en PostgreSQL ✅
 *     PRUEBA 5: deleteTire (id=3)       → elimina de PostgreSQL ✅
 *
 *
 * PASO 4 — Mostrar los logs en el servidor (Terminal 1)
 * ------------------------------------------------------
 *   Mientras el cliente ejecuta, en la terminal del servidor se ven:
 *     - Los logs de auditoría:   [SOAP LOG] ... Operación: getTires ...
 *     - Las queries de Hibernate: select/insert/update/delete
 *     - El SecurityHandler:       "Petición aceptada" o "Petición bloqueada"
 *
 *
 * PUERTOS ACTIVOS DURANTE LA DEMO
 * --------------------------------
 *   8081 → Spring Boot  (API REST con JWT)
 *   8085 → GlassFish    (Web JSF)
 *   9090 → SoapServer   (Servicio SOAP)
 *
 * =============================================================================
 */
public class DemoComandos {
    // Esta clase existe solo como contenedor de documentación.
}
