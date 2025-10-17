/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Principal;

import Modelo.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class MainTest {

    @Test
    public void testFlujoCompletoMVC() {
        // 🧠 Simulamos lo que haría el usuario desde Main.java, pero sin usar JOptionPane
        controladorCompetidor controlador = new controladorCompetidor();

        Competidor c1 = new ciclistaVelocidad("Juan", 25, "Colombia", 10, 1.80, 70, 9.3);
        Competidor c2 = new ciclistaResistencia("Pedro", 27, "México", 12, 1.75, 68, 120.5);

        controlador.agregarCompetidor(c1);
        controlador.agregarCompetidor(c2);

        for (Competidor c : controlador.getLista()) {
            c.actualizarRanking(40, true);
        }

        String salida = controlador.mostrarCompetidores();

        assertTrue(salida.contains("Juan"), "Debe mostrar al competidor Juan");
        assertTrue(salida.contains("Pedro"), "Debe mostrar al competidor Pedro");
        assertTrue(salida.contains("Velocidad"), "Debe mostrar tipo Velocidad");
        assertTrue(salida.contains("Resistencia"), "Debe mostrar tipo Resistencia");

        List<Competidor> lista = controlador.getLista();
        assertEquals(2, lista.size(), "Debe haber dos competidores registrados");

        assertTrue(lista.get(0).getRanking() < 10 || lista.get(1).getRanking() < 12,
                   "El ranking debe haberse actualizado tras la competencia");
    }
}
