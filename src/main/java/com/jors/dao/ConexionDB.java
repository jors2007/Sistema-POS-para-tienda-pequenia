package com.jors.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class ConexionDB {
    private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
    private static final String URL = dotenv.get("DB_URL");
    private static final String USER = dotenv.get("DB_USER");
    private static final String PASSWORD = dotenv.get("DB_PASSWORD");

    public static Connection obtenerConexion() throws SQLException{
        if (URL == null || USER == null || PASSWORD == null){
            throw new SQLException("Faltan variables de entorno de la base de datos en el archivo .env"); 
        }
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
