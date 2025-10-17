/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
public class Competidor {
    private String nombre;
    private int edad;
    private String pais;
    private int ranking;
    private double estatura;
    private double peso;

    public Competidor(String nombre, int edad, String pais, int ranking, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.ranking = ranking;
        this.estatura = estatura;
        this.peso = peso;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPais() { return pais; }
    public int getRanking() { return ranking; }
    public double getEstatura() { return estatura; }
    public double getPeso() { return peso; }

    public void setRanking(int ranking) { this.ranking = ranking; }

    // Métodos sobrecargados
    public void actualizarRanking(int puntos) {
        ranking -= puntos / 10; 
    }

    public void actualizarRanking(int puntos, boolean bonificacion) {
        ranking -= bonificacion ? puntos / 8 : puntos / 10;
    }

    // Sobreescritura
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", País: " + pais + ", Edad: " + edad + ", Ranking: " + ranking + ", Estatura: " + estatura + "m, Peso: " + peso + "kg";
    }
}
