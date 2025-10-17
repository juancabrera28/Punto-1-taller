/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanc
 */
import java.util.ArrayList;

public class controladorCompetidor {
    // Lista privada con los competidores registrados
    private ArrayList<Competidor> lista = new ArrayList<>();

    // Agregar competidor a la lista
    public void agregarCompetidor(Competidor c) {
        lista.add(c);
    }

    // Retornar la lista (solo lectura)
    public ArrayList<Competidor> getLista() {
        return lista;
    }

    // Mostrar todos los competidores en texto
    public String mostrarCompetidores() {
        if (lista.isEmpty()) {
            return "No hay competidores registrados.";
        }

        StringBuilder sb = new StringBuilder();
        for (Competidor c : lista) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}

