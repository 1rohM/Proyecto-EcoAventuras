/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author montesdeoca
 */
public class ConexionBD {

    private String host;
    private int port;
    private String db;
    private String user;
    private String pass;
    private String schema;

    public ConexionBD() {
        this("localhost", 5432, "ecoaventura", "postgres", "152800", "public");
    }

    public ConexionBD(String host, int port, String db, String user, String pass, String schema) {
        this.host = host;
        this.port = port;
        this.db = db;
        this.user = user;
        this.pass = pass;
        this.schema = schema;
    }

    public Connection getConnection() throws SQLException {
        String url = String.format("jdbc:postgresql://%s:%d/%s?currentSchema=%s",
                host, port, db, schema);
        return DriverManager.getConnection(url, user, pass);
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setDb(String db) {
        this.db = db;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public void setSchema(String schema) {
        this.schema = schema;
    }
}
