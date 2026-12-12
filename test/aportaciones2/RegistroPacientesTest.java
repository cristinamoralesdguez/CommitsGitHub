package aportaciones2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Aportaciones.PacienteIdentificado;
import Aportaciones.RegistroPacientes;

public class RegistroPacientesTest {

    private RegistroPacientes registro;
    private PacienteIdentificado paciente1;
    private PacienteIdentificado paciente2;

    // Se ejecuta antes de cada prueba
    @BeforeEach
    public void preparar() {
        registro = new RegistroPacientes();
        paciente1 = new PacienteIdentificado("Ana", "García", 25, "Mujer", true);
        paciente2 = new PacienteIdentificado("Carlos", "Lopez", 30, "Hombre", true);
    }

    // PRUEBA 1: Registrar y encontrar un paciente
    @Test
    public void testRegistrarPaciente() {
    	registro.registrarPaciente(paciente1);
    	PacienteIdentificado encontrado = registro.buscarPaciente(paciente1.getCodigo());
    	assertSame(paciente1, encontrado);
    }

    // PRUEBA 2: Buscar un paciente que no existe
    @Test
    public void testBuscarPacienteInexistente() {
    	PacienteIdentificado encontrado = registro.buscarPaciente("PAC999999");
    	assertNull(encontrado);
    }

    // PRUEBA 3: Registrar varios pacientes
    @Test
    public void testRegistrarVariosPacientes() {
        registro.registrarPaciente(paciente1);
        registro.registrarPaciente(paciente2);

        assertSame(paciente1, registro.buscarPaciente(paciente1.getCodigo()));

        assertSame(paciente2, registro.buscarPaciente(paciente2.getCodigo()));
    }

    // PRUEBA 4: Comprobar que los códigos son diferentes
    @Test
    public void testCodigosDiferentes() {
        assertNotEquals(paciente1.getCodigo(), paciente2.getCodigo());
    }
}

