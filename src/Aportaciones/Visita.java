package Aportaciones;

import java.time.LocalDate;

public class Visita {

	// Atributos
	private LocalDate fecha;
	private String observaciones;
	private String resultado;

	// Constructor
	public Visita(LocalDate fecha, String observaciones, String resultado) {
		this.fecha = fecha;
		this.observaciones = observaciones;
		this.resultado = resultado;
	}

	// Getters
	public LocalDate getFecha() {
		return fecha;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public String getResultado() {
		return resultado;
	}

	// Método para mostrar la información de la visita
	public void mostrarVisita() {

		System.out.println("Fecha: " + fecha);
		System.out.println("Observaciones: " + observaciones);
		System.out.println("Resultado: " + resultado);
	}
}
