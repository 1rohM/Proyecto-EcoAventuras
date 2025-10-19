/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ecoaventura_p1;

import Controlador.JuegoController;
import Conexion.ConexionBD;

/**
 *
 * @author montesdeoca
 */
public class Ecoaventura_p1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ConexionBD cx = new ConexionBD();
        new JuegoController(cx).mostrarMenuInicio();
    }

}
