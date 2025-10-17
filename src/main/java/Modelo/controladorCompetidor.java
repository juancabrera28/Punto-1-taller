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
    private ArrayList<Competidor> lista = new ArrayList<>();

    public void agregarCompetidor(Competidor c) {
        lista.add(c);
    }

    public ArrayList<Competidor> getLista() {
        return lista;
    }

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

