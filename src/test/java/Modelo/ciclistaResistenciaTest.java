/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ciclistaResistenciaTest {

    @Test
    public void testConstructorYToString() {
        ciclistaResistencia r = new ciclistaResistencia("Pedro", 24, "Ecuador", 5, 1.78, 70, 120.5);
        String salida = r.toString();
        assertTrue(salida.contains("Resistencia"));
        assertTrue(salida.contains("120.5"));
        assertTrue(salida.contains("Pedro"));
    }

    @Test
    public void testKilometrosRecorridosValidos() {
        ciclistaResistencia r = new ciclistaResistencia("Laura", 23, "Perú", 14, 1.68, 60, 90.0);
        assertTrue(r.toString().contains("90.0"));
    }
}
