/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import DAO.JugadorDAO;

import Vista.MenuInicio;
import Vista.Registro;
import Conexion.ConexionBD;
import Vista.InicioSesion;
import Vista.MenuS;
import javax.swing.*;
import java.sql.SQLException;

/**
 *
 * @author montesdeoca
 */
public class JuegoController {

    private final JugadorDAO dao;
    private MenuInicio menu;

    public JuegoController(ConexionBD cx) {
        this.dao = new JugadorDAO(cx);
    }

    public void mostrarMenuInicio() {
        SwingUtilities.invokeLater(() -> {
            menu = new MenuInicio(this);
            menu.setVisible(true);
        });
    }

    public void traerMenuAlFrente() {
        if (menu != null) {
            menu.setVisible(true);
            menu.setState(javax.swing.JFrame.NORMAL);
            menu.toFront();
            menu.requestFocus();
        }
    }

    public void mostrarSesion() {
        InicioSesion v = new InicioSesion();
        v.setController(this);
        v.setLocationRelativeTo(menu);
        v.setVisible(true);
    }

    public void mostrarRegistro() {
        Registro f = new Registro();
        f.setController(this);
        f.setLocationRelativeTo(menu);
        f.setVisible(true);
    }

    public void mostrarSmenu() {
        MenuS n = new MenuS();
        n.setController(this);
        n.setLocationRelativeTo(menu);
        n.setVisible(true);
    }

    public boolean nicknameExiste(String nick) {
        return dao.nicknameExiste(nick);
    }

    public String registrarJugador(String nick, int edad) throws SQLException {
        return dao.registrarJugador(new Modelo.Jugador(nick, edad));
    }

}
