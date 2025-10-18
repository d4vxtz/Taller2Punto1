/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Fondista extends Competidor {
    private double resistenciaVO2max; 

    public Fondista(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, double resistencia) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.resistenciaVO2max = resistencia;
    }

    @Override
    public String toString() {
        return "Tipo: Fondista, " + super.toString() + ", Resistencia: " + this.resistenciaVO2max + " VO2max";
    }
}