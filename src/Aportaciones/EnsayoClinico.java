package Aportaciones;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;

public class EnsayoClinico {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Creamos el registro general de pacientes
        RegistroPacientes registro = new RegistroPacientes();

        // Creamos un historial clínico para cada paciente
        HashMap<String, HistorialClinico> historiales = new HashMap<>();

        int opcion;

        // MENÚ PRINCIPAL
        do {

            System.out.println("\n===== ENSAYO CLÍNICO =====");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("3. Buscar paciente");
            System.out.println("4. Asignar pacientes a grupos");
            System.out.println("5. Añadir visita médica");
            System.out.println("6. Consultar historial clínico");
            System.out.println("7. Contar visitas de un paciente");
            System.out.println("8. Buscar visita por fecha");
            System.out.println("9. Salir");

            System.out.print("Seleccione una opción: ");

            try {

                opcion = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                opcion = 0;

            }

            switch (opcion) {

                case 1:
                    registrarPaciente(scanner, registro, historiales);
                    break;

                case 2:
                    registro.mostrarPacientes();
                    break;

                case 3:
                    buscarPaciente(scanner, registro);
                    break;

                case 4:
                    registro.ejecutarAsignacion();
                    break;

                case 5:
                    añadirVisita(scanner, registro, historiales);
                    break;

                case 6:
                    consultarHistorial(scanner, registro, historiales);
                    break;

                case 7:
                    contarVisitas(scanner, registro, historiales);
                    break;

                case 8:
                    buscarVisita(scanner, registro, historiales);
                    break;

                case 9:
                    System.out.println("Finalizando el ensayo clínico. ¡Gracias!");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtelo de nuevo.");

            }

        } while (opcion != 9);

        scanner.close();

    }


    // MÉTODO PARA REGISTRAR PACIENTES

    public static void registrarPaciente(
            Scanner scanner,
            RegistroPacientes registro,
            HashMap<String, HistorialClinico> historiales) {

        System.out.print("Indique su nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Indique su apellido: ");
        String apellido = scanner.nextLine();

        System.out.println("Hola, " + nombre + " " + apellido
                + ", gracias por participar.");

        System.out.print("Introduzca su edad: ");

        int edad;

        try {

            edad = Integer.parseInt(scanner.nextLine());

        } catch (NumberFormatException e) {

            System.out.println("La edad debe ser un número.");
            return;

        }

        // Comprobamos que el participante sea mayor de edad

        if (edad < 18) {

            System.out.println("No tiene la edad mínima para participar.");
            System.out.println("Lo sentimos, no cumple los criterios del ensayo.");
            return;

        }

        System.out.println("Cumple los requisitos. Puede continuar.");

        System.out.print("Indique su sexo: ");
        String sexo = scanner.nextLine();

        System.out.print("Para proceder deberá aceptar los términos y condiciones. Escriba SÍ: ");
        String confirmacion = scanner.nextLine();

        // Comprobamos si acepta los términos

        if (confirmacion.equalsIgnoreCase("SÍ")) {

            // Creamos el paciente identificado

            PacienteIdentificado paciente =
                    new PacienteIdentificado(
                            nombre, apellido, edad, sexo, true);

            // Registramos al paciente

            registro.registrarPaciente(paciente);

            // Creamos su historial clínico

            historiales.put(
                    paciente.getCodigo(),
                    new HistorialClinico());

            System.out.println("Gracias por participar.");
            System.out.println("Su código de participante es: "
                    + paciente.getCodigo());

        } else {

            System.out.println("No ha aceptado los términos y condiciones.");

        }

    }


    // MÉTODO PARA BUSCAR PACIENTES

    public static void buscarPaciente(
            Scanner scanner,
            RegistroPacientes registro) {

        System.out.print("Introduzca el código del paciente: ");
        String codigo = scanner.nextLine();

        PacienteIdentificado paciente = registro.buscarPaciente(codigo);

        if (paciente != null) {

            System.out.println("Paciente encontrado:");
            System.out.println("Código: " + paciente.getCodigo());
            System.out.println("Nombre: " + paciente.getNombre());
            System.out.println("Sexo: " + paciente.getSexo());
            System.out.println("Grupo: " + paciente.getGrupo());

        } else {

            System.out.println("No existe ningún paciente con ese código.");

        }

    }


    // MÉTODO PARA AÑADIR VISITAS

    public static void añadirVisita(
            Scanner scanner,
            RegistroPacientes registro,
            HashMap<String, HistorialClinico> historiales) {

        System.out.print("Introduzca el código del paciente: ");
        String codigo = scanner.nextLine();

        PacienteIdentificado paciente = registro.buscarPaciente(codigo);

        if (paciente == null) {

            System.out.println("Paciente no encontrado.");
            return;

        }

        System.out.print("Introduzca la fecha (AAAA-MM-DD): ");
        String fechaTexto = scanner.nextLine();

        try {

            LocalDate fecha = LocalDate.parse(fechaTexto);

            System.out.print("Introduzca las observaciones: ");
            String observaciones = scanner.nextLine();

            System.out.print("Introduzca el resultado: ");
            String resultado = scanner.nextLine();

            // Creamos una nueva visita

            Visita visita = new Visita(fecha, observaciones, resultado);

            // Añadimos la visita al historial correspondiente

            historiales.get(codigo).añadirVisita(visita);

        } catch (DateTimeParseException e) {

            System.out.println("Formato de fecha incorrecto. Utilice AAAA-MM-DD.");

        }

    }


    // MÉTODO PARA CONSULTAR EL HISTORIAL CLÍNICO

    public static void consultarHistorial(
            Scanner scanner,
            RegistroPacientes registro,
            HashMap<String, HistorialClinico> historiales) {

        System.out.print("Introduzca el código del paciente: ");
        String codigo = scanner.nextLine();

        PacienteIdentificado paciente = registro.buscarPaciente(codigo);

        if (paciente == null) {

            System.out.println("Paciente no encontrado.");
            return;

        }

        System.out.println("Historial clínico de " + paciente.getNombre() + ":");

        historiales.get(codigo).mostrarHistorial();

    }


    // MÉTODO PARA CONTAR VISITAS

    public static void contarVisitas(
            Scanner scanner,
            RegistroPacientes registro,
            HashMap<String, HistorialClinico> historiales) {

        System.out.print("Introduzca el código del paciente: ");
        String codigo = scanner.nextLine();

        PacienteIdentificado paciente = registro.buscarPaciente(codigo);

        if (paciente == null) {

            System.out.println("Paciente no encontrado.");
            return;

        }

        // Utilizamos el método recursivo de HistorialClinico

        int total = historiales.get(codigo).contarVisitas(0);

        System.out.println("El paciente " + paciente.getNombre()
                + " tiene " + total + " visitas registradas.");

    }


    // MÉTODO PARA BUSCAR VISITAS POR FECHA

    public static void buscarVisita(
            Scanner scanner,
            RegistroPacientes registro,
            HashMap<String, HistorialClinico> historiales) {

        System.out.print("Introduzca el código del paciente: ");
        String codigo = scanner.nextLine();

        PacienteIdentificado paciente = registro.buscarPaciente(codigo);

        if (paciente == null) {

            System.out.println("Paciente no encontrado.");
            return;

        }

        System.out.print("Introduzca la fecha de la visita (AAAA-MM-DD): ");
        String fechaTexto = scanner.nextLine();

        try {

            LocalDate fecha = LocalDate.parse(fechaTexto);

            // Buscamos la visita en el historial del paciente

            Visita visita = historiales.get(codigo).buscarVisita(fecha);

            if (visita != null) {

                System.out.println("Visita encontrada:");
                visita.mostrarVisita();

            } else {

                System.out.println("No existe ninguna visita en esa fecha.");

            }

        } catch (DateTimeParseException e) {

            System.out.println("Formato de fecha incorrecto. Utilice AAAA-MM-DD.");

        }

    }

}
