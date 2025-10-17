/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
public class ciclistaVelocidad extends Competidor {
    private double tiempoPromedio;

    public ciclistaVelocidad(String nombre, int edad, String pais, int ranking, double estatura, double peso, double tiempoPromedio) {
        super(nombre, edad, pais, ranking, estatura, peso);
        this.tiempoPromedio = tiempoPromedio;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Velocidad | Tiempo promedio: " + tiempoPromedio + " s";
    }
}
