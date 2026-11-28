package Aportaciones;

import java.util.ArrayList;

public class RegistroPacientes {
	private ArrayList<PacienteIdentificado> listaPacientes;

    public RegistroPacientes() {
        listaPacientes = new ArrayList<>();
    }

    public void registrarPaciente(PacienteIdentificado paciente) {
        listaPacientes.add(paciente);
    }
    
    public void mostrarPacientes() {
        for (int i = 0; i < listaPacientes.size(); i++) {
            PacienteIdentificado paciente = listaPacientes.get(i);
            System.out.println("Código: " + paciente.getCodigo());
            System.out.println("Nombre: " + paciente.getNombre());
        }
    }
    public PacienteIdentificado buscarPaciente(String codigo) {
        for (PacienteIdentificado paciente : listaPacientes) {
            if (codigo.equals(paciente.getCodigo())) {
                return paciente;
            }
        }
        return null;
    }

public void ejecutarAsignacion() {

    int mitad = listaPacientes.size() / 2;

    // Creamos dos tareas
    Asignacion tarea1 = new Asignacion(listaPacientes, 0, mitad);

    Asignacion tarea2 = new Asignacion(listaPacientes, mitad, listaPacientes.size());

    // Creamos los hilos
    Thread hilo1 = new Thread(tarea1, "Hilo 1");
    Thread hilo2 = new Thread(tarea2, "Hilo 2");

    // Iniciamos los hilos
    hilo1.start();
    hilo2.start();

    // Esperamos a que terminen los dos
    try {
        hilo1.join();
        hilo2.join();

    } catch (InterruptedException e) {
        System.out.println("Se ha interrumpido la asignación");
        Thread.currentThread().interrupt();
    }

    System.out.println("Asignación finalizada.");
}
}
