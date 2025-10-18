/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Competidor {
    protected String nombre;
    protected int edad;
    protected String pais;
    protected int rankingMundial;
    protected double estatura;
    protected double peso;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getRankingMundial() {
        return rankingMundial;
    }
    
    public void actualizarRanking(int puntosObtenidos) {
        if (puntosObtenidos > 0) {
            this.rankingMundial -= (puntosObtenidos / 10);
            if (this.rankingMundial < 1) {
                this.rankingMundial = 1;
            }
        }
    }

 
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", País: " + pais + ", Ranking: " + rankingMundial;
    }
}