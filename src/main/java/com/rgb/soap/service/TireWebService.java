package com.rgb.soap.service;

import com.rgb.soap.dao.TireDAO;
import com.rgb.soap.model.Tire;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.jws.HandlerChain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

/**
 * Servicio SOAP para la gestión de neumáticos.
 *
 * @WebService  → Convierte esta clase en un servicio SOAP accesible por red.
 *               JAX-WS genera automáticamente el WSDL en: http://localhost:9090/ws/tires?wsdl
 *
 * @HandlerChain → Activa el manejador de seguridad definido en handlers.xml
 *                 (comprueba la cabecera "X-Auth-Token" en cada petición SOAP)
 *
 * Flujo de una petición SOAP:
 *   Cliente → [SecurityHandler valida token] → TireWebService → TireDAO → PostgreSQL
 */
@WebService(serviceName = "TireService")
@HandlerChain(file = "handlers.xml")
public class TireWebService {

    // Logger para registrar cada operación con su hora y resultado (auditoría)
    private static final Logger LOG = Logger.getLogger(TireWebService.class.getName());

    // El DAO es quien habla con la BD. El servicio solo delega en él.
    private final TireDAO tireDAO = new TireDAO();

    // -------------------------------------------------------------------------
    // READ - Obtener todos los neumáticos
    // -------------------------------------------------------------------------

    /**
     * Devuelve la lista completa de neumáticos almacenados en la BD.
     * Operación SOAP: getTires (sin parámetros)
     */
    @WebMethod(operationName = "getTires")
    public List<Tire> getTires() {
        List<Tire> result = tireDAO.findAll();
        log("getTires", "sin parámetros", result.size() + " registros devueltos");
        return result;
    }

    // -------------------------------------------------------------------------
    // READ - Obtener un neumático por ID
    // -------------------------------------------------------------------------

    /**
     * Busca y devuelve un neumático por su id.
     * Devuelve null si no existe.
     * Operación SOAP: getTireById
     */
    @WebMethod(operationName = "getTireById")
    public Tire getTireById(@WebParam(name = "id") int id) {
        Tire found = tireDAO.findById(id);
        log("getTireById", "id=" + id, found != null ? "Encontrado: " + found.getBrand() : "No encontrado");
        return found;
    }

    // -------------------------------------------------------------------------
    // CREATE - Añadir un neumático nuevo
    // -------------------------------------------------------------------------

    /**
     * Crea un nuevo neumático en la BD con la marca y modelo indicados.
     * El id lo genera PostgreSQL automáticamente (SERIAL / IDENTITY).
     * Operación SOAP: addTire
     */
    @WebMethod(operationName = "addTire")
    public String addTire(
            @WebParam(name = "brand") String brand,
            @WebParam(name = "model") String model) {
        try {
            Tire created = tireDAO.create(brand, model);
            String result = "Neumático '" + brand + " " + model + "' añadido con ID: " + created.getId();
            log("addTire", "brand=" + brand + ", model=" + model, result);
            return result;
        } catch (Exception e) {
            String err = "Error al añadir: " + e.getMessage();
            log("addTire", "brand=" + brand + ", model=" + model, err);
            return err;
        }
    }

    // -------------------------------------------------------------------------
    // UPDATE - Modificar un neumático existente
    // -------------------------------------------------------------------------

    /**
     * Actualiza la marca y el modelo de un neumático existente identificado por su id.
     * Operación SOAP: updateTire
     */
    @WebMethod(operationName = "updateTire")
    public String updateTire(
            @WebParam(name = "id") int id,
            @WebParam(name = "brand") String brand,
            @WebParam(name = "model") String model) {
        try {
            boolean updated = tireDAO.update(id, brand, model);
            String result = updated
                    ? "Actualizado ID " + id + " → '" + brand + " " + model + "'"
                    : "Error: No se encontró ningún neumático con ID: " + id;
            log("updateTire", "id=" + id + ", brand=" + brand + ", model=" + model, result);
            return result;
        } catch (Exception e) {
            String err = "Error al actualizar: " + e.getMessage();
            log("updateTire", "id=" + id, err);
            return err;
        }
    }

    // -------------------------------------------------------------------------
    // DELETE - Eliminar un neumático
    // -------------------------------------------------------------------------

    /**
     * Elimina un neumático de la BD por su id.
     * Operación SOAP: deleteTire
     */
    @WebMethod(operationName = "deleteTire")
    public String deleteTire(@WebParam(name = "id") int id) {
        try {
            boolean deleted = tireDAO.delete(id);
            String result = deleted
                    ? "Neumático con ID " + id + " eliminado correctamente"
                    : "Error: No se encontró ningún neumático con ID: " + id;
            log("deleteTire", "id=" + id, result);
            return result;
        } catch (Exception e) {
            String err = "Error al eliminar: " + e.getMessage();
            log("deleteTire", "id=" + id, err);
            return err;
        }
    }

    // -------------------------------------------------------------------------
    // Sistema de auditoría / logging
    // -------------------------------------------------------------------------

    /**
     * Registra cada operación SOAP con: fecha/hora, nombre de la operación,
     * parámetros de entrada y resultado. Útil para depuración y auditoría.
     */
    private void log(String operacion, String entrada, String salida) {
        String msg = String.format("[SOAP LOG] %s | Operación: %-15s | Entrada: %-40s | Respuesta: %s",
                LocalDateTime.now(), operacion, entrada, salida);
        LOG.info(msg);
        System.out.println(msg);
    }
}
