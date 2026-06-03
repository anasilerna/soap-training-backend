package com.rgb.soap.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase utilitaria que gestiona el EntityManagerFactory (EMF).
 *
 * ¿Qué es el EntityManagerFactory?
 *   Es la "fábrica" que crea EntityManagers (conexiones lógicas con la BD).
 *   Crearlo es costoso (lee persistence.xml, conecta con la BD, inicializa Hibernate),
 *   por eso se crea UNA SOLA VEZ al arrancar la app y se reutiliza siempre.
 *   → Patrón Singleton aplicado al EMF.
 *
 * ¿Qué es el EntityManager (EM)?
 *   Es la pieza central de JPA: representa una "sesión" con la BD.
 *   Se crea para cada operación (o grupo de operaciones) y luego se cierra.
 *   Es quien ejecuta las consultas JPQL y gestiona las transacciones.
 *
 * Diferencia con JDBC:
 *   JDBC → escribes SQL a mano y gestionas la conexión tú mismo.
 *   JPA  → trabajas con objetos Java y JPA genera el SQL por ti.
 */
public class JPAUtil {

    /**
     * El EMF se inicializa una sola vez cuando la clase se carga en memoria.
     * "SoapTrainingPU" es el nombre de la unidad de persistencia definida en persistence.xml.
     * Hibernate lee ese fichero y establece la conexión con PostgreSQL.
     */
    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("SoapTrainingPU");

    // Constructor privado: nadie puede instanciar esta clase, solo se usa estáticamente
    private JPAUtil() {}

    /**
     * Devuelve el EntityManagerFactory compartido por toda la aplicación.
     * Llama a EMF.createEntityManager() para obtener un EntityManager por operación.
     */
    public static EntityManagerFactory getEMF() {
        return EMF;
    }

    /**
     * Cierra el EMF al apagar la aplicación.
     * Libera las conexiones de la pool y los recursos de Hibernate.
     * Se debería llamar desde un ShutdownHook o al final del main().
     */
    public static void shutdown() {
        if (EMF != null && EMF.isOpen()) {
            EMF.close();
        }
    }
}
