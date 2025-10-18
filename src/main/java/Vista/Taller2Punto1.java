/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.Competidor;
import Modelo.Fondista;
import Modelo.Velocista;
import javax.swing.JOptionPane;


/**
 *
 * @author user juan.villegas_s
 */
public class Taller2Punto1 {
    public static void main(String[] args) {

        Competidor[] competidores = new Competidor[2];

        competidores[0] = new Velocista("Mariana Pajón", 30, "Colombia", 5, 1.65, 60, 750.5);
        competidores[1] = new Fondista("Egan Bernal", 25, "Colombia", 10, 1.75, 65, 88.2);

        competidores[1].actualizarRanking(50);

        String reporte = "--- Reporte de Competidores ---\n";
        for (Competidor c : competidores) {
            reporte += c.toString() + "\n"; 
        }

        Velocista velocista = (Velocista) competidores[0];
        reporte += "\n--- Pruebas ---\n";
        reporte += velocista.obtenerTipoPrueba() + "\n";
        reporte += velocista.obtenerTipoPrueba(500) + "\n";

        JOptionPane.showMessageDialog(null, reporte);
    }
}