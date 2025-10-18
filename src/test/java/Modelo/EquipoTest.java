/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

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
public class EquipoTest {

    @Test
    public void testAgregarCompetidor() {
        System.out.println("Ejecutando test de integración ");
        Equipo instance = new Equipo("Equipo de Prueba", "Colombia", 5);
        Competidor c = new Velocista("Mariana P.", 30, "Colombia", 5, 1.65, 60, 750);
        instance.agregarCompetidor(c);
        Competidor competidorRecuperado = instance.getCompetidor(0);

        assertNotNull(competidorRecuperado); 
        assertEquals("Mariana P.", competidorRecuperado.getNombre());
        System.out.println("¡Prueba de integración finalizada con éxito!");
    }
    @Test
    public void testBuscarCompetidor() {
        System.out.println("Probando el método buscarCompetidor...");
        
        Equipo equipo = new Equipo("Equipo de Prueba", "Colombia", 5);
        Competidor comp1 = new Velocista("Mariana P.", 30, "Colombia", 5, 1.65, 60, 750.5);
        Competidor comp2 = new Fondista("Egan B.", 25, "Colombia", 10, 1.75, 65, 88.2);
        
        equipo.agregarCompetidor(comp1);
        equipo.agregarCompetidor(comp2);
        
        Competidor encontrado = equipo.buscarCompetidor("Egan B.");
        assertNotNull(encontrado); 
        assertEquals("Egan B.", encontrado.getNombre()); 
        Competidor noEncontrado = equipo.buscarCompetidor("Nairo Quintana");
        assertNull(noEncontrado); 
    }
}
