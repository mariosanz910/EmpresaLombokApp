package es.empresa.model;

import lombok.AllArgsConstructor;
import lombok.Data;

// Relaciona empleado + proyecto + horas
@Data
@AllArgsConstructor
public class Tarea {

    private Empleado empleado; // Quién trabaja
    private Proyecto proyecto; // En qué proyecto
    private int horas;         // Cuántas horas
}

// VERSIÓN SIN LOMBOK:

/*
package es.empresa.model;

// ----------------------------------------------
// Esta clase representa una tarea
// Relaciona un empleado con un proyecto y cuántas horas trabajó
// ----------------------------------------------
public class Tarea {

    // -------------------------
    // Atributos (propiedades)
    // -------------------------
    private Empleado empleado; // Quién trabaja
    private Proyecto proyecto; // En qué proyecto
    private int horas;         // Cuántas horas trabajó

    // -------------------------
    // Constructor
    // -------------------------
    // Permite crear un objeto Tarea con empleado, proyecto y horas
    public Tarea(Empleado empleado, Proyecto proyecto, int horas) {
        this.empleado = empleado;   // Asigna el empleado al atributo
        this.proyecto = proyecto;   // Asigna el proyecto al atributo
        this.horas = horas;         // Asigna las horas al atributo
    }

    // -------------------------
    // GETTERS
    // -------------------------
    // Permiten leer los valores de los atributos desde fuera de la clase

    public Empleado getEmpleado() {
        return empleado;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    public int getHoras() {
        return horas;
    }

    // -------------------------
    // SETTERS
    // -------------------------
    // Permiten cambiar los valores de los atributos desde fuera de la clase

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    // -------------------------
    // Método toString
    // -------------------------
    // Permite imprimir el objeto de forma legible en consola
    @Override
    public String toString() {
        return "Tarea{" +
                "empleado=" + empleado +
                ", proyecto=" + proyecto +
                ", horas=" + horas +
                '}';
    }
}
*/