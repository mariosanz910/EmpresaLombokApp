package es.empresa.model;

import lombok.AllArgsConstructor;
import lombok.Data;

// Representa un trabajador
@Data
@AllArgsConstructor
public class Empleado {

    private int id;        // Identificador
    private String nombre; // Nombre del empleado
}

// VERSIÓN SIN LOMBOK:

/*
package es.empresa.model;

// ----------------------------------------------
// Esta clase representa a un empleado de la empresa
// ----------------------------------------------
public class Empleado {

    // -------------------------
    // Atributos (propiedades)
    // -------------------------
    private int id;        // Identificador del empleado
    private String nombre; // Nombre del empleado

    // -------------------------
    // Constructor
    // -------------------------
    // Permite crear un objeto Empleado con id y nombre
    public Empleado(int id, String nombre) {
        this.id = id;       // Asigna el id al atributo de la clase
        this.nombre = nombre; // Asigna el nombre al atributo de la clase
    }

    // -------------------------
    // GETTERS
    // -------------------------
    // Permiten leer los valores de los atributos desde fuera de la clase

    public int getId() {
        return id; // Devuelve el id del empleado
    }

    public String getNombre() {
        return nombre; // Devuelve el nombre del empleado
    }

    // -------------------------
    // SETTERS
    // -------------------------
    // Permiten cambiar los valores de los atributos desde fuera de la clase

    public void setId(int id) {
        this.id = id; // Cambia el id del empleado
    }

    public void setNombre(String nombre) {
        this.nombre = nombre; // Cambia el nombre del empleado
    }

    // -------------------------
    // Método toString
    // -------------------------
    // Permite imprimir el objeto de forma legible en consola
    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    // Opcional:
    // Se podrían añadir equals() y hashCode() si quieres comparar objetos Empleado
}

*/