package es.empresa.service;

import es.empresa.model.Empleado;
import es.empresa.model.Proyecto;
import es.empresa.model.Tarea;
import org.springframework.stereotype.Service;

import java.util.*;

// Lógica principal de la aplicación
@Service
public class GestionHorasService {

    private Map<Integer, Empleado> empleados = new HashMap<>();
    private Map<Integer, Proyecto> proyectos = new HashMap<>();
    private List<Tarea> tareas = new ArrayList<>();

    // Se ejecuta al iniciar la app
    public GestionHorasService() {

        empleados.put(1, new Empleado(1, "Ana"));
        empleados.put(2, new Empleado(2, "Luis"));
        empleados.put(3, new Empleado(3, "Marta"));
        empleados.put(4, new Empleado(4, "Pedro"));
        empleados.put(5, new Empleado(5, "Lucía"));

        for (int i = 1; i <= 10; i++) {
            proyectos.put(i, new Proyecto(i, "Proyecto " + i));
        }
    }

    public void registrarTarea(int idEmpleado, int idProyecto, int horas) {
        Empleado e = empleados.get(idEmpleado);
        Proyecto p = proyectos.get(idProyecto);

        if (e != null && p != null && horas > 0) {
            tareas.add(new Tarea(e, p, horas));
        } else  {
            System.out.println("No existe el empleado con el id: " + idEmpleado);
        }
    }

    public int horasEmpleado(int idEmpleado) {
        int total = 0;
        for (Tarea t : tareas) {
            if (t.getEmpleado().getId() == idEmpleado) {
                total += t.getHoras();
            }
        }
        return total;
    }

    public int horasProyecto(int idProyecto) {
        int total = 0;
        for (Tarea t : tareas) {
            if (t.getProyecto().getId() == idProyecto) {
                total += t.getHoras();
            }
        }
        return total;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}
