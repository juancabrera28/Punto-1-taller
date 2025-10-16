/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
public class ciclistaResistencia extends Competidor {
    private double kilometrosRecorridos;

    public ciclistaResistencia(String nombre, int edad, String pais, int ranking, double estatura, double peso, double km) {
        super(nombre, edad, pais, ranking, estatura, peso);
        this.kilometrosRecorridos = km;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Resistencia | Km recorridos: " + kilometrosRecorridos;
    }
}
