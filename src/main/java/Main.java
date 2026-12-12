import java.sql.Connection;
import java.sql.SQLException;

import com.jors.dao.ConexionDB;

public class Main {
    public static void main(String[] args) {
        System.out.println("Intentando conectar a la base de datos...");

        // try-with-resources cierra la conexión automáticamente al terminar el bloque
        try (Connection conn = ConexionDB.obtenerConexion()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("¡Conexión exitosa a: " + conn.getCatalog() + "!");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código de error SQL: " + e.getErrorCode());
        }
    }
}