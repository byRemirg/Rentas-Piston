package RentasPistón;

import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;

public class InicioSesion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel panelPrincipal;
	private JTextField campoCorreo;
	private JPasswordField campoContrasena;
	
	private final ConexionMySQL conector;

	private final Color COLOR_PRINCIPAL = new Color(0, 64, 128);
	private final Color COLOR_FONDO_CAMPO = new Color(240, 240, 240);
	private final Color COLOR_LINK = new Color(0, 123, 255); 

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				new InicioSesion().setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public InicioSesion() {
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
		
		JLabel lblTitulo = new JLabel("Iniciar Sesión");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 48));
		lblTitulo.setForeground(COLOR_PRINCIPAL);
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10, 30, 416, 50);
		panelPrincipal.add(lblTitulo);
		
		JLabel lblSubtitulo = new JLabel("Rentas Pistón");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 24));
		lblSubtitulo.setForeground(Color.DARK_GRAY);
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setBounds(10, 80, 416, 30);
		panelPrincipal.add(lblSubtitulo);
		
		JLabel lblLogo = new JLabel();
		lblLogo.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Logo.jpg"));
		lblLogo.setBounds(150, 130, 150, 150);
		panelPrincipal.add(lblLogo);
		
		JLabel lblCorreo = new JLabel("Correo Electrónico");
		lblCorreo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblCorreo.setBounds(25, 300, 200, 30);
		panelPrincipal.add(lblCorreo);
		
		campoCorreo = new JTextField();
		campoCorreo.setBackground(COLOR_FONDO_CAMPO);
		campoCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		campoCorreo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.LIGHT_GRAY));
		campoCorreo.setBounds(25, 335, 390, 40);
		panelPrincipal.add(campoCorreo);
		
		JLabel lblContrasena = new JLabel("Contraseña");
		lblContrasena.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblContrasena.setBounds(25, 410, 200, 30);
		panelPrincipal.add(lblContrasena);
		
		campoContrasena = new JPasswordField();
		campoContrasena.setBackground(COLOR_FONDO_CAMPO);
		campoContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		campoContrasena.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.LIGHT_GRAY));
		campoContrasena.setBounds(25, 445, 390, 40);
		panelPrincipal.add(campoContrasena);
		
		JLabel lblPregunta = new JLabel("¿Aún no tienes cuenta?");
		lblPregunta.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblPregunta.setBounds(70, 560, 160, 30);
		panelPrincipal.add(lblPregunta);
		
		JLabel lblLinkRegistro = new JLabel("<html><u>Regístrate aquí</u></html>");
		lblLinkRegistro.setForeground(COLOR_LINK);
		lblLinkRegistro.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblLinkRegistro.setBounds(230, 560, 150, 30);
		lblLinkRegistro.setHorizontalAlignment(SwingConstants.LEFT);
		panelPrincipal.add(lblLinkRegistro);
		
		lblLinkRegistro.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				new Registro().setVisible(true);
				dispose();
			}
			public void mouseEntered(MouseEvent e) {
				lblLinkRegistro.setForeground(new Color(0, 150, 255));
			}
			public void mouseExited(MouseEvent e) {
				lblLinkRegistro.setForeground(COLOR_LINK);
			}
		});
		
		JButton btnContinuar = new JButton("Continuar");
		btnContinuar.setForeground(Color.WHITE);
		btnContinuar.setBackground(COLOR_PRINCIPAL);
		btnContinuar.setFont(new Font("Segoe UI", Font.BOLD, 22));
		btnContinuar.setBorderPainted(false);
		btnContinuar.setFocusPainted(false);
		btnContinuar.setBounds(110, 610, 210, 55);
		panelPrincipal.add(btnContinuar);
		
		btnContinuar.addActionListener(this::handleLoginAction);
	}
	
	/** Maneja la lógica de autenticación del usuario. */
	private void handleLoginAction(ActionEvent e) {
		String correo = campoCorreo.getText().trim();
		String contrasena = new String(campoContrasena.getPassword());

		if (correo.isEmpty() || contrasena.isEmpty()) {
			JOptionPane.showMessageDialog(panelPrincipal, "Correo y contraseña son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		final String SQL = "SELECT idUsuario, Contraseña FROM usuario WHERE Correo = ?";
		
		try (Connection con = conector.conectar();
			 PreparedStatement ps = con != null ? con.prepareStatement(SQL) : null) 
		{
			if (con == null) {
				JOptionPane.showMessageDialog(panelPrincipal, "No se pudo conectar a la base de datos.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			ps.setString(1, correo);
			
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					int idUsuarioLogueado = rs.getInt("idUsuario");
					String contrasenaDeDB = rs.getString("Contraseña");
					
					if (contrasena.equals(contrasenaDeDB)) {
						JOptionPane.showMessageDialog(panelPrincipal, "¡Inicio de sesión exitoso!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
						new MenuPrincipal(idUsuarioLogueado).setVisible(true);
						dispose();
					} else {
						JOptionPane.showMessageDialog(panelPrincipal, "Correo o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
				} else {
					JOptionPane.showMessageDialog(panelPrincipal, "Correo o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}

		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(panelPrincipal, "Error al consultar la base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
		}
	}
}