/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class controladorCompetidorTest {

    @Test
    public void testAgregarCompetidorYMostrar() {
        controladorCompetidor ctrl = new controladorCompetidor();
        Competidor c1 = new ciclistaVelocidad("Andrés", 25, "Colombia", 15, 1.75, 70, 9.2);
        Competidor c2 = new ciclistaResistencia("Camila", 27, "Chile", 18, 1.68, 62, 110.0);

        ctrl.agregarCompetidor(c1);
        ctrl.agregarCompetidor(c2);

        String resultado = ctrl.mostrarCompetidores();

        assertTrue(resultado.contains("Andrés"));
        assertTrue(resultado.contains("Camila"));
        assertTrue(resultado.contains("Resistencia"));
    }

    @Test
    public void testListaNoVacia() {
        controladorCompetidor ctrl = new controladorCompetidor();
        ctrl.agregarCompetidor(new Competidor("Prueba", 20, "Uruguay", 100, 1.80, 70));
        assertFalse(ctrl.getLista().isEmpty());
    }
}
