package Aportaciones;

import java.util.ArrayList;

public class HistorialClinico {

	// Lista que almacena las visitas
	private ArrayList<Visita> listaVisitas;

	// Constructor
	public HistorialClinico() {
		listaVisitas = new ArrayList<>();
	}

	// Método para añadir una visita
	public void añadirVisita(Visita visita) {
		listaVisitas.add(visita);
		System.out.println("Visita añadida correctamente.");
	}

	// Método para mostrar todas las visitas
	public void mostrarHistorial() {
		if (listaVisitas.isEmpty()) {
			System.out.println("El paciente no tiene visitas registradas.");
			return;
		}

		for (Visita visita : listaVisitas) {
			System.out.println("-------");
			visita.mostrarVisita();
		}
	}

	// Método recursivo para contar las visitas
	public int contarVisitas(int posicion) {
		// CASO BASE
		if (posicion == listaVisitas.size()) {
			return 0;
		}
		// LLAMADA RECURSIVA
		return 1 + contarVisitas(posicion + 1);
	}

	// Método para buscar una visita por fecha
	public Visita buscarVisita(java.time.LocalDate fecha) {
		for (Visita visita : listaVisitas) {
			if (visita.getFecha().equals(fecha)) {
				return visita;
			}
		}
		return null;
	}
}
