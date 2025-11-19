package RentasPistón;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

	// ⚠️ ¡Importante! Este es el driver moderno de MySQL.
	private static final String CONTROLADOR = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/rentas";
	private static final String USUARIO = "root";
	private static final String CLAVE = "b2209mls"; // Asegúrate que esta sea tu contraseña

	public Connection conectar() {
		Connection conexion = null;

		try {
			Class.forName(CONTROLADOR);
			conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
			
			// Si llega aquí, la conexión fue exitosa
			System.out.println("🚀 ¡Conexión OK!"); 

		} catch (ClassNotFoundException e) {
			System.err.println("❌ Error al cargar el controlador (Revisa el .jar)");
			e.printStackTrace();

		} catch (SQLException e) {
			System.err.println("❌ Error en la conexión (Revisa URL, usuario o contraseña)");
			e.printStackTrace();
		}

		return conexion;
	}

	/**
	 * MÉTODO MAIN PARA PROBAR LA CONEXIÓN
	 */
	public static void main(String[] args) {
		
		System.out.println("Iniciando prueba de conexión...");
		
		// 1. Creamos un objeto de nuestra clase (porque conectar() no es static)
		ConexionMySQL conector = new ConexionMySQL();
		
		// 2. Llamamos al método conectar()
		Connection conn = conector.conectar();
		
		// 3. (Buena práctica) Cerramos la conexión si se logró establecer
		if (conn != null) {
			try {
				conn.close();
				System.out.println("Prueba finalizada. Conexión cerrada.");
			} catch (SQLException e) {
				System.err.println("Error al cerrar la conexión de prueba.");
			}
		} else {
			System.err.println("La prueba de conexión falló.");
		}
	}
}