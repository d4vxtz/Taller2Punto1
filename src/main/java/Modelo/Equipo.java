/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Equipo {
    private String nombre;
    private String pais;
    private Competidor[] competidores;
    private int contadorCompetidores;

    public Equipo(String nombre, String pais, int maxCompetidores) {
        this.nombre = nombre;
        this.pais = pais;
        this.competidores = new Competidor[maxCompetidores];
        this.contadorCompetidores = 0;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void agregarCompetidor(Competidor c) {
        if (contadorCompetidores < competidores.length) {
            competidores[contadorCompetidores] = c;
            contadorCompetidores++;
        }
    }

    public Competidor getCompetidor(int indice) {
        if (indice >= 0 && indice < contadorCompetidores) {
            return competidores[indice];
        }
        return null;
    }

    public Competidor buscarCompetidor(String nombre) {
        for (int i = 0; i < contadorCompetidores; i++) {
            if (competidores[i].getNombre().equalsIgnoreCase(nombre)) {
                return competidores[i];
            }
        }
        return null;
    }

    public int getNumeroDeCompetidores() {
        return contadorCompetidores;
    }

    @Override
    public String toString() {
        String reporte = "--- Equipo: " + nombre + " (" + pais + ") ---\n";
        for (int i = 0; i < contadorCompetidores; i++) {
            reporte += "  - " + competidores[i].getNombre() + "\n";
        }
        return reporte;
    }
}