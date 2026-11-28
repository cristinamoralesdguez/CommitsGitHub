package Aportaciones;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class Asignacion implements Runnable {

    private ArrayList<PacienteIdentificado> listaPacientes;
    private int inicio;
    private int fin;

    // Constructor
    public Asignacion(ArrayList<PacienteIdentificado> listaPacientes, int inicio, int fin) {
        this.listaPacientes = listaPacientes;
        this.inicio = inicio;
        this.fin = fin;
    }

	// Método que ejecutará cada hilo
    @Override
    public void run() {

        for (int i = inicio; i < fin; i++) {

            PacienteIdentificado paciente = listaPacientes.get(i);

            // Evitamos modificar simultáneamente al mismo paciente
            synchronized (paciente) {

                if (paciente.getGrupo() == null) {

                    boolean aleatorio =
                        ThreadLocalRandom.current().nextBoolean();

                    if (aleatorio) {
                        paciente.setGrupo("A");
                    } else {
                        paciente.setGrupo("B");
                    }

                    System.out.println( Thread.currentThread().getName() + " ha asignado al paciente " + paciente.getCodigo() + " al grupo "+ paciente.getGrupo()
                    );
                }
            }
        }
    }
}

