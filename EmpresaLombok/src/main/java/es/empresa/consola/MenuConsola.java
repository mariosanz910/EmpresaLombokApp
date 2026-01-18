package es.empresa.consola;

import es.empresa.service.GestionHorasService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

// Menú por consola
@Component
public class MenuConsola implements CommandLineRunner {

    private final GestionHorasService service;

    public MenuConsola(GestionHorasService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n1. Registrar tarea");
            System.out.println("2. Ver horas empleado");
            System.out.println("3. Ver horas proyecto");
            System.out.println("4. Ver tareas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Empleado: ");
                    int e = sc.nextInt();
                    System.out.print("Proyecto: ");
                    int p = sc.nextInt();
                    System.out.print("Horas: ");
                    int h = sc.nextInt();
                    service.registrarTarea(e, p, h);
                }
                case 2 -> {
                    System.out.print("Empleado: ");
                    System.out.println(service.horasEmpleado(sc.nextInt()));
                }
                case 3 -> {
                    System.out.print("Proyecto: ");
                    System.out.println(service.horasProyecto(sc.nextInt()));
                }
                case 4 -> service.getTareas().forEach(System.out::println);
            }

        } while (opcion != 0);
    }
}
