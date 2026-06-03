package com.rgb.soap.doc;

/*
 * =============================================================================
 * TAREA 4 — Comparación SOAP vs REST
 * =============================================================================
 *
 * ┌─────────────────────┬──────────────────────────────┬──────────────────────────────┐
 * │ Característica      │ SOAP                         │ REST                         │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Significado         │ Simple Object Access Protocol│ Representational State       │
 * │                     │                              │ Transfer                     │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Formato             │ Solo XML (obligatorio)        │ JSON, XML, texto... flexible │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Protocolo           │ HTTP, SMTP, TCP...           │ Solo HTTP/HTTPS              │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Contrato            │ WSDL obligatorio             │ No obligatorio (OpenAPI       │
 * │                     │ (define todo el servicio)    │ opcional)                    │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Verbos HTTP         │ Solo POST para todo          │ GET, POST, PUT, DELETE       │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Seguridad           │ WS-Security (cabecera XML)   │ JWT, OAuth2 (cabecera HTTP)  │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Rendimiento         │ Más lento (XML pesado)       │ Más rápido (JSON ligero)     │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Uso típico          │ Banca, seguros, sistemas     │ Apps móviles, APIs públicas, │
 * │                     │ empresariales legacy          │ microservicios               │
 * ├─────────────────────┼──────────────────────────────┼──────────────────────────────┤
 * │ Facilidad           │ Más complejo de implementar  │ Más sencillo y flexible      │
 * └─────────────────────┴──────────────────────────────┴──────────────────────────────┘
 *
 * EJEMPLO PRÁCTICO — Misma operación "obtener neumáticos" en ambos:
 *
 *   REST:
 *     GET http://localhost:8081/api/tires
 *     → Respuesta JSON:  [{"id":1,"brand":"Michelin","model":"Pilot"}]
 *
 *   SOAP:
 *     POST http://localhost:9090/ws/tires
 *     → Petición XML:
 *       <soapenv:Envelope>
 *         <soapenv:Header><ApiKey>12345</ApiKey></soapenv:Header>
 *         <soapenv:Body><tns:getTires/></soapenv:Body>
 *       </soapenv:Envelope>
 *     → Respuesta XML: <getTiresResponse><return><brand>Michelin</brand>...
 *
 * CONCLUSIÓN:
 *   REST es más moderno, ligero y fácil de usar.
 *   SOAP es más robusto, tiene contrato estricto (WSDL) y mejor soporte de seguridad
 *   estándar. Se sigue usando en entornos empresariales donde el contrato formal
 *   entre sistemas es crítico (ej: bancos, sistemas de pago).
 *
 * =============================================================================
 * TAREA 5 — Interpretación del WSDL generado
 * =============================================================================
 *
 * El WSDL (Web Services Description Language) es el "contrato" del servicio SOAP.
 * JAX-WS lo genera automáticamente en: http://localhost:9090/ws/tires?wsdl
 *
 * ESTRUCTURA DEL WSDL (de arriba a abajo):
 *
 * 1. <definitions>
 *    └─ Elemento raíz. Define el nombre del servicio y los namespaces XML.
 *       name="TireService" → el nombre que pusimos en @WebService(serviceName="TireService")
 *
 * 2. <types>
 *    └─ Define los tipos de datos XML que usa el servicio.
 *       Aquí aparece la clase Tire con sus campos: id, brand, model.
 *       Se genera a partir de la clase Tire.java con sus getters.
 *
 * 3. <message>
 *    └─ Define cada mensaje que entra o sale del servicio.
 *       Hay uno por cada operación y dirección (petición y respuesta):
 *         - getTires         → mensaje de petición (sin parámetros)
 *         - getTiresResponse → mensaje de respuesta (devuelve lista de Tire)
 *         - addTire          → petición con parámetros brand y model
 *         - addTireResponse  → respuesta con un String
 *         ... (igual para getTireById, updateTire, deleteTire)
 *
 * 4. <portType>
 *    └─ Define las OPERACIONES disponibles del servicio (como una interfaz Java).
 *       Cada <operation> tiene un <input> (petición) y un <output> (respuesta).
 *       Es el "menú" de lo que puede hacer el servicio.
 *
 * 5. <binding>
 *    └─ Especifica el PROTOCOLO y FORMATO de cada operación.
 *       style="document" y use="literal" → el formato estándar moderno de SOAP.
 *       transport="http://schemas.xmlsoap.org/soap/http" → usa HTTP como transporte.
 *
 * 6. <service>
 *    └─ Indica la URL exacta donde está disponible el servicio.
 *       location="http://localhost:9090/ws/tires"
 *       Es lo que usa el cliente para saber dónde conectarse.
 *
 * RESUMEN VISUAL:
 *
 *   <definitions>          ← Cabecera general
 *     <types>              ← Clases Java → XML Schema (Tire, etc.)
 *     <message>            ← Paquetes de datos (petición y respuesta por operación)
 *     <portType>           ← Lista de operaciones disponibles (como una interfaz)
 *     <binding>            ← Cómo se envían los datos (protocolo SOAP sobre HTTP)
 *     <service>            ← Dónde está el servicio (la URL)
 *   </definitions>
 */
public class SoapDocumentacion {
    // Esta clase existe solo como contenedor de documentación.
    // Ver los comentarios de arriba para la comparación SOAP vs REST
    // y la interpretación del WSDL.
}
