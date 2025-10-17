/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ciclistaVelocidadTest {

    @Test
    public void testConstructorYToString() {
        ciclistaVelocidad v = new ciclistaVelocidad("Sofía", 27, "Argentina", 8, 1.70, 63, 9.5);
        String salida = v.toString();
        assertTrue(salida.contains("Velocidad"));
        assertTrue(salida.contains("9.5"));
        assertTrue(salida.contains("Sofía"));
    }

    @Test
    public void testHerenciaDeCompetidor() {
        ciclistaVelocidad v = new ciclistaVelocidad("Luis", 21, "México", 12, 1.72, 68, 9.8);
        assertEquals("Luis", v.getNombre());
        assertEquals(21, v.getEdad());
    }
}