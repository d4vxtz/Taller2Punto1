/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import javax.swing.JOptionPane;
import Modelo.Competencia;
import Modelo.Equipo;
import Modelo.Fondista;
import Modelo.Velocista;


/**
 *
 * @author user
 */
public class PruebaCompleta {

    public static void main(String[] args) {
        Competencia mundial = new Competencia("Mundial de Ciclismo", 10);
        Equipo equipo = new Equipo("Equipo de Prueba", "Colombia", 5);

        Velocista comp1 = new Velocista("Mariana P.", 30, "Colombia", 5, 1.65, 60, 750.5);
        Fondista comp2 = new Fondista("Egan B.", 25, "Colombia", 10, 1.75, 65, 88.2);

        equipo.agregarCompetidor(comp1);
        equipo.agregarCompetidor(comp2);
        mundial.agregarEquipo(equipo);
        JOptionPane.showMessageDialog(null, mundial.toString());
    }
}
