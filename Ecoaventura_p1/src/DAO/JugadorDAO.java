/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Modelo.Jugador;
import Conexion.ConexionBD;

import java.sql.*;

public class JugadorDAO {

    private final ConexionBD cx;

    public JugadorDAO(ConexionBD cx) {
        this.cx = cx;
    }

    public boolean nicknameExiste(String nickname) {
        final String sql = "SELECT 1 FROM usuario WHERE LOWER(nombre)=LOWER(?) LIMIT 1";
        try (Connection cn = cx.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nickname);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String registrarJugador(Jugador j) throws SQLException {
        final String sqlUsuario
                = "INSERT INTO usuario (nombre, edad) VALUES (?, ?) RETURNING nombre";

        try (Connection cn = cx.getConnection(); PreparedStatement ps = cn.prepareStatement(sqlUsuario)) {

            ps.setString(1, j.getNickname());   // nickname -> nombre
            ps.setInt(2, j.getEdad());

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getString("nombre");
            }

        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                throw new SQLException("El nickname ya existe.", e);
            }
            throw e;
        }
    }
}
