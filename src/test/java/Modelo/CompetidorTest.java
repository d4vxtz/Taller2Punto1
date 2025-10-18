/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import Modelo.Competidor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author user
 */
public class CompetidorTest {

    @Test
    public void testActualizarRanking() {
        System.out.println("Probando el método actualizarRanking...");
        
        Competidor instance = new Competidor("Ciclista de Prueba", 25, "Colombia", 100, 1.80, 75);
        int puntosObtenidos = 50;
        instance.actualizarRanking(puntosObtenidos);
        int rankingEsperado = 95;
        assertEquals(rankingEsperado, instance.getRankingMundial());
        
        System.out.println("¡Prueba unitaria finalizada con éxito!");
    }
}