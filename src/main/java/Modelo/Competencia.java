/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Competencia {
    private String nombreEvento;
    private Equipo[] equipos;
    private int contadorEquipos;

    public Competencia(String nombreEvento, int maxEquipos) {
        this.nombreEvento = nombreEvento;
        this.equipos = new Equipo[maxEquipos];
        this.contadorEquipos = 0;
    }

    public void agregarEquipo(Equipo e) {
        if (contadorEquipos < equipos.length) {
            equipos[contadorEquipos] = e;
            contadorEquipos++;
        }
    }

    public Equipo buscarEquipo(String nombre) {
        for (int i = 0; i < contadorEquipos; i++) {
            if (equipos[i].getNombre().equalsIgnoreCase(nombre)) {
                return equipos[i];
            }
        }
        return null;
    }

    public String generarReporteDeEquipo(String nombreEquipo) {
        Equipo equipoBuscado = buscarEquipo(nombreEquipo);
        if (equipoBuscado != null) {
            return equipoBuscado.toString();
        } else {
            return "El equipo '" + nombreEquipo + "' no fue encontrado en la competencia.";
        }
    }

    @Override
    public String toString() {
        String reporte = "=== Evento: " + nombreEvento + " ===\n";
        for (int i = 0; i < contadorEquipos; i++) {
            reporte += equipos[i].toString();
        }
        return reporte;
    }
}
