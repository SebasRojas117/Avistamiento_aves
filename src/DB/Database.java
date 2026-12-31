package DB;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
 
public class Database {

    private static final String URL = System.getenv().getOrDefault(
            "DB_URL", "jdbc:mysql://127.0.0.1:3306/avistamiento_aves");
    private static final String USUARIO = System.getenv().getOrDefault(
            "DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault(
            "DB_PASSWORD", "");
 
    public static Connection conectar() {

        Connection conexion = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos.");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver de MySQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
        return conexion;
    }
 
    public static void desconectar(Connection conexion) {

        if (conexion != null) {

            try {
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}

 