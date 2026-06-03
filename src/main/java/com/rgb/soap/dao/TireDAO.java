package com.rgb.soap.dao;

import com.rgb.soap.model.Tire;
import com.rgb.soap.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad Tire.
 *
 * El DAO es la capa responsable de hablar con la base de datos.
 * Separa la lógica de acceso a datos del resto de la aplicación,
 * lo que hace el código más limpio y fácil de mantener.
 *
 * Cada método:
 *   1. Abre un EntityManager (conexión lógica con la BD)
 *   2. Realiza la operación JPA
 *   3. Cierra el EntityManager en el bloque finally (siempre, aunque haya error)
 */
public class TireDAO {

    // -------------------------------------------------------------------------
    // READ - Obtener todos los neumáticos
    // -------------------------------------------------------------------------

    /**
     * Devuelve una lista con TODOS los neumáticos de la BD.
     * Usa JPQL (lenguaje de consulta de JPA, similar a SQL pero con nombres de clases Java).
     */
    public List<Tire> findAll() {
        // Abrimos la conexión lógica con la BD
        EntityManager em = JPAUtil.getEMF().createEntityManager();
        try {
            // JPQL: SELECT * FROM tabla "tire" (JPA usa el nombre de la clase, no la tabla)
            return em.createQuery("SELECT t FROM Tire t ORDER BY t.id", Tire.class)
                     .getResultList();
        } finally {
            // Cerramos siempre para no dejar conexiones abiertas (memory leak)
            em.close();
        }
    }

    // -------------------------------------------------------------------------
    // READ - Obtener un neumático por su ID
    // -------------------------------------------------------------------------

    /**
     * Busca un neumático por su clave primaria (id).
     * Devuelve null si no existe ninguno con ese id.
     */
    public Tire findById(int id) {
        EntityManager em = JPAUtil.getEMF().createEntityManager();
        try {
            // em.find() equivale a: SELECT * FROM tire WHERE id = ?
            return em.find(Tire.class, id);
        } finally {
            em.close();
        }
    }

    // -------------------------------------------------------------------------
    // CREATE - Insertar un neumático nuevo
    // -------------------------------------------------------------------------

    /**
     * Inserta un neumático nuevo en la BD y devuelve el objeto con el id generado.
     * La transacción garantiza que si algo falla, no se guarda nada (atomicidad).
     */
    public Tire create(String brand, String model) {
        EntityManager em = JPAUtil.getEMF().createEntityManager();
        try {
            // Iniciamos la transacción (obligatorio para operaciones que modifican datos)
            em.getTransaction().begin();

            // Creamos el objeto Tire (sin id, lo genera PostgreSQL automáticamente)
            Tire tire = new Tire();
            tire.setBrand(brand);
            tire.setModel(model);

            // persist() = INSERT INTO tire (brand, model) VALUES (?, ?)
            // Después del commit, tire.getId() ya tiene el id asignado por la BD
            em.persist(tire);

            // Confirmamos la transacción: los datos se escriben en la BD
            em.getTransaction().commit();

            return tire;
        } catch (Exception e) {
            // Si algo falla, deshacemos todos los cambios de esta transacción
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e; // Relanzamos para que el servicio pueda informar del error
        } finally {
            em.close();
        }
    }

    // -------------------------------------------------------------------------
    // UPDATE - Modificar un neumático existente
    // -------------------------------------------------------------------------

    /**
     * Actualiza la marca y el modelo de un neumático existente.
     * Devuelve false si no existe ningún neumático con ese id.
     */
    public boolean update(int id, String brand, String model) {
        EntityManager em = JPAUtil.getEMF().createEntityManager();
        try {
            // Primero buscamos si existe
            Tire tire = em.find(Tire.class, id);
            if (tire == null) {
                return false; // No existe → no se puede actualizar
            }

            em.getTransaction().begin();

            // Modificamos los campos directamente sobre el objeto gestionado por JPA
            // JPA detecta el cambio y genera: UPDATE tire SET brand=?, model=? WHERE id=?
            tire.setBrand(brand);
            tire.setModel(model);

            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    // -------------------------------------------------------------------------
    // DELETE - Eliminar un neumático
    // -------------------------------------------------------------------------

    /**
     * Elimina un neumático de la BD por su id.
     * Devuelve false si no existe ningún neumático con ese id.
     */
    public boolean delete(int id) {
        EntityManager em = JPAUtil.getEMF().createEntityManager();
        try {
            Tire tire = em.find(Tire.class, id);
            if (tire == null) {
                return false; // No existe → no se puede borrar
            }

            em.getTransaction().begin();

            // remove() = DELETE FROM tire WHERE id = ?
            em.remove(tire);

            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
