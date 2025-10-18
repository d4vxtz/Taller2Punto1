
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Velocista extends Competidor {
    private double potenciaPromedio;

    public Velocista(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, double potenciaPromedio) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.potenciaPromedio = potenciaPromedio;
    }

    @Override
    public String toString() {
        return "Tipo: Velocista, " + super.toString() + ", Potencia: " + this.potenciaPromedio + "W";
    }

    public String obtenerTipoPrueba() {
        return "Prueba de velocidad pura.";
    }

    public String obtenerTipoPrueba(int distancia) {
        if (distancia <= 200) {
            return "Prueba de velocidad: Sprint 200m.";
        } else {
            if (distancia > 200 && distancia <= 500) {
                return "Prueba de velocidad: Kilómetro contra reloj.";
            } else {
                return "Prueba de velocidad de larga distancia.";
            }
        }
    }
}
