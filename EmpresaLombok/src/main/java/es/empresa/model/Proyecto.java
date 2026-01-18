package es.empresa.model;

import lombok.AllArgsConstructor;
import lombok.Data;

// Representa un proyecto
@Data
@AllArgsConstructor
public class Proyecto {

    private int id;        // Identificador
    private String nombre; // Nombre del proyecto
}

// VERSIÓN SIN LOMBOK:

/*
package es.empresa.model;

// ----------------------------------------------
// Esta clase representa un proyecto de la empresa
// ----------------------------------------------
public class Proyecto {

    // -------------------------
    // Atributos (propiedades)
    // -------------------------
    private int id;        // Identificador del proyecto
    private String nombre; // Nombre del proyecto

    // -------------------------
    // Constructor
    // -------------------------
    // Permite crear un objeto Proyecto con id y nombre
    public Proyecto(int id, String nombre) {
        this.id = id;       // Asigna el id al atributo de la clase
        this.nombre = nombre; // Asigna el nombre al atributo de la clase
    }

    // -------------------------
    // GETTERS
    // -------------------------
    // Permiten leer los valores de los atributos desde fuera de la clase

    public int getId() {
        return id; // Devuelve el id del proyecto
    }

    public String getNombre() {
        return nombre; // Devuelve el nombre del proyecto
    }

    // -------------------------
    // SETTERS
    // -------------------------
    // Permiten cambiar los valores de los atributos desde fuera de la clase

    public void setId(int id) {
        this.id = id; // Cambia el id del proyecto
    }

    public void setNombre(String nombre) {
        this.nombre = nombre; // Cambia el nombre del proyecto
    }

    // -------------------------
    // Método toString
    // -------------------------
    // Permite imprimir el objeto de forma legible en consola
    @Override
    public String toString() {
        return "Proyecto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
*/