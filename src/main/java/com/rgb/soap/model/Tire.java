package com.rgb.soap.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA que representa un neumático.
 *
 * Esta clase tiene DOBLE función:
 *   1. Entidad JPA → JPA la mapea a la tabla "tire" de PostgreSQL
 *   2. Objeto SOAP  → JAX-WS la serializa a XML para enviársela al cliente SOAP
 *
 * Anotaciones JPA utilizadas:
 *   @Entity     → Le dice a JPA que esta clase representa una tabla de la BD
 *   @Table      → Especifica el nombre exacto de la tabla en PostgreSQL (tire)
 *   @Id         → Marca el campo "id" como clave primaria de la tabla
 *   @GeneratedValue → El id lo genera PostgreSQL automáticamente (equivale a SERIAL)
 *   @Column     → Configura la columna: nullable=false = NOT NULL en la BD
 */
@Entity
@Table(name = "tire")
public class Tire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PostgreSQL genera el id (SERIAL/IDENTITY)
    private int id;

    @Column(nullable = false) // columna NOT NULL en la BD
    private String brand;

    @Column(nullable = false) // columna NOT NULL en la BD
    private String model;

    /**
     * Constructor vacío OBLIGATORIO:
     * - JPA lo necesita para reconstruir objetos desde la BD
     * - JAX-WS lo necesita para deserializar el XML de las peticiones SOAP
     */
    public Tire() {}

    /** Constructor de conveniencia para crear neumáticos con todos sus datos */
    public Tire(int id, String brand, String model) {
        this.id = id;
        this.brand = brand;
        this.model = model;
    }

    // Getters y Setters (necesarios para JPA y para JAX-WS)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
}
