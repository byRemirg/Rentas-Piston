package RentasPistón;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Registro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel panelPrincipal;
	private JTextField campoCorreo;
	private JPasswordField campoContrasena;
	private JPasswordField campoConfirmarContrasena;
	
	private final Color COLOR_PRINCIPAL = new Color(0, 64, 128);
	private final Color COLOR_BORDE_CAMPO = new Color(180, 180, 180);
	
	private final ConexionMySQL conector;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				new Registro().setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Registro() {
		conector = new ConexionMySQL();
		setupVentana();
		setupComponentes();
	}
	
	private void setupVentana() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Logo.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 750);
		panelPrincipal = new JPanel();
		panelPrincipal.setBackground(Color.WHITE);
		panelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(panelPrincipal);
		panelPrincipal.setLayout(null);
	}
	
	private void setupComponentes() {
		
		JLabel lblTitulo = new JLabel("Crear Cuenta");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 45));
		lblTitulo.setForeground(COLOR_PRINCIPAL);
		lblTitulo.setBounds(10, 30, 416, 50);
		panelPrincipal.add(lblTitulo);
		
		JLabel lblCorreo = new JLabel("Correo Electrónico");
		lblCorreo.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblCorreo.setBounds(25, 140, 250, 30);
		panelPrincipal.add(lblCorreo);
		
		campoCorreo = new JTextField();
		campoCorreo.setBackground(new Color(240, 240, 240));
		campoCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		campoCorreo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, COLOR_BORDE_CAMPO));
		campoCorreo.setBounds(25, 175, 390, 40);
		panelPrincipal.add(campoCorreo);
		
		JLabel lblContrasena = new JLabel("Contraseña");
		lblContrasena.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblContrasena.setBounds(25, 270, 200, 30);
		panelPrincipal.add(lblContrasena);
		
		campoContrasena = new JPasswordField();
		campoContrasena.setBackground(new Color(240, 240, 240));
		campoContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		campoContrasena.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, COLOR_BORDE_CAMPO));
		campoContrasena.setBounds(25, 305, 390, 40);
		panelPrincipal.add(campoContrasena);
		
		JLabel lblConfirmarContrasena = new JLabel("Confirmar Contraseña");
		lblConfirmarContrasena.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblConfirmarContrasena.setBounds(25, 400, 416, 30);
		panelPrincipal.add(lblConfirmarContrasena);
		
		campoConfirmarContrasena = new JPasswordField();
		campoConfirmarContrasena.setBackground(new Color(240, 240, 240));
		campoConfirmarContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		campoConfirmarContrasena.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, COLOR_BORDE_CAMPO));
		campoConfirmarContrasena.setBounds(25, 435, 390, 40);
		panelPrincipal.add(campoConfirmarContrasena);
		
		JButton btnRegistrar = new JButton("Registrar Cuenta");
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 22));
		btnRegistrar.setBackground(COLOR_PRINCIPAL);
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.setBounds(110, 610, 210, 55);
		panelPrincipal.add(btnRegistrar);
		
		btnRegistrar.addActionListener(this::handleRegistrationAction);
	}
	
	/** Maneja la lógica de registro y acceso a la aplicación. */
	private void handleRegistrationAction(ActionEvent e) {
		String correo = campoCorreo.getText().trim();
		String contrasena = new String(campoContrasena.getPassword());
		String confirmarContrasena = new String(campoConfirmarContrasena.getPassword());

		// 1. Validaciones
		if (correo.isEmpty() || contrasena.isEmpty() || confirmarContrasena.isEmpty()) {
			JOptionPane.showMessageDialog(panelPrincipal, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		if (!contrasena.equals(confirmarContrasena)) {
			JOptionPane.showMessageDialog(panelPrincipal, "Las contraseñas no coinciden", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		if (!correo.endsWith("@gmail.com")) {
			JOptionPane.showMessageDialog(panelPrincipal, "El correo electrónico debe ser de @gmail.com", "Error de Correo", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		final String SQL_CHECK = "SELECT idUsuario FROM usuario WHERE Correo = ?";
		final String SQL_INSERT = "INSERT INTO usuario (Correo, Contraseña) VALUES (?, ?)";

		try (Connection con = conector.conectar();
             PreparedStatement psCheck = con != null ? con.prepareStatement(SQL_CHECK) : null)
		{
			if (con == null) {
				JOptionPane.showMessageDialog(panelPrincipal, "No se pudo conectar a la base de datos.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			// 2. Verificar existencia del correo
			psCheck.setString(1, correo);
			try (ResultSet rs = psCheck.executeQuery()) {
				if (rs.next()) {
					JOptionPane.showMessageDialog(panelPrincipal, "El correo electrónico ya está registrado.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
			}

			// 3. Ejecutar inserción
			try (PreparedStatement psInsert = con.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
				psInsert.setString(1, correo);
				psInsert.setString(2, contrasena);

				int rowsAffected = psInsert.executeUpdate();

				if (rowsAffected > 0) {
					
					int nuevoIdUsuario = -1;
					try (ResultSet rsKeys = psInsert.getGeneratedKeys()) {
						if(rsKeys.next()) {
							nuevoIdUsuario = rsKeys.getInt(1);
						}
					}
					
					if (nuevoIdUsuario != -1) {
						JOptionPane.showMessageDialog(panelPrincipal, "¡Registro y acceso exitosos!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
						new MenuPrincipal(nuevoIdUsuario).setVisible(true);
					} else {
						JOptionPane.showMessageDialog(panelPrincipal, "¡Registro exitoso! Por favor, inicia sesión.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
						new InicioSesion().setVisible(true);
					}
					
					dispose();
					
				} else {
					JOptionPane.showMessageDialog(panelPrincipal, "No se pudo completar el registro", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(panelPrincipal, "Error al guardar en la base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
		}
	}
}