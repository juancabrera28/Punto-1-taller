/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
public class Main {
    public static void main(String[] args) {
        controladorCompetidor control = new controladorCompetidor();
        vistaCompetidor vista = new vistaCompetidor();

        Competidor c1 = new ciclistaVelocidad("Juan", 25, "Colombia", 12, 1.78, 70, 9.5);
        Competidor c2 = new ciclistaResistencia("Luis", 28, "México", 20, 1.80, 75, 120);

        c1.actualizarRanking(50);
        c2.actualizarRanking(40, true);

        control.agregarCompetidor(c1);
        control.agregarCompetidor(c2);

        vista.mostrarMensaje(control.mostrarCompetidores());
    }
}
