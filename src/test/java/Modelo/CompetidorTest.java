/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompetidorTest {

    @Test
    public void testActualizarRankingBasico() {
        Competidor c = new Competidor("Juan", 25, "Colombia", 50, 1.78, 70);
        c.actualizarRanking(20);
        assertEquals(48, c.getRanking());
    }

    @Test
    public void testActualizarRankingBonificacion() {
        Competidor c = new Competidor("Ana", 23, "Ecuador", 40, 1.68, 60);
        c.actualizarRanking(40, true);
        assertEquals(35, c.getRanking());
    }
}
