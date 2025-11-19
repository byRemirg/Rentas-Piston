package RentasPistón;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class MenuPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel panelPrincipal;
	
	private int idUsuarioActivo;
	private ConexionMySQL conector;
	private JLabel lblTotalPropiedades;
	private JLabel lblTotalVehiculos;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuPrincipal frame = new MenuPrincipal(1);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MenuPrincipal(int idUsuario) {
		this.idUsuarioActivo = idUsuario;
		this.conector = new ConexionMySQL();
		
		setupVentana();
		setupComponentes();
		
		// Cargar conteo de propiedades y vehículos
		cargarResumen();
	}

	private void setupVentana() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Logo.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 750);
		panelPrincipal = new JPanel();
		panelPrincipal.setBackground(new Color(255, 255, 255));
		panelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(panelPrincipal);
		panelPrincipal.setLayout(null);
	}
	
	private void setupComponentes() {
		JLabel lblRentasPistn = new JLabel("Rentas Pistón");
		lblRentasPistn.setForeground(new Color(255, 255, 255));
		lblRentasPistn.setHorizontalAlignment(SwingConstants.CENTER);
		lblRentasPistn.setFont(new Font("Tahoma", Font.BOLD, 50));
		lblRentasPistn.setBounds(10, 10, 416, 66);
		panelPrincipal.add(lblRentasPistn);
		
		// Labels de Resumen
		lblTotalPropiedades = new JLabel("Propiedades Registradas: 0");
		lblTotalPropiedades.setForeground(new Color(255, 255, 255));
		lblTotalPropiedades.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTotalPropiedades.setHorizontalAlignment(SwingConstants.CENTER);
		lblTotalPropiedades.setBounds(87, 86, 258, 25);
		panelPrincipal.add(lblTotalPropiedades);

		lblTotalVehiculos = new JLabel("Vehículos Registrados: 0");
		lblTotalVehiculos.setForeground(new Color(255, 255, 255));
		lblTotalVehiculos.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTotalVehiculos.setHorizontalAlignment(SwingConstants.CENTER);
		lblTotalVehiculos.setBounds(87, 115, 258, 25);
		panelPrincipal.add(lblTotalVehiculos);
		
		// Botón Agregar (Texto)
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnAgregar.setHorizontalAlignment(SwingConstants.LEFT);
		btnAgregar.setForeground(new Color(255, 255, 255));
		btnAgregar.setBackground(new Color(0, 90, 181));
		btnAgregar.setBounds(165, 177, 180, 70);
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Agregar(idUsuarioActivo).setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnAgregar);
		
		// Botón Agregar (Icono)
		JButton btnAgregarIcono = new JButton("+");
		btnAgregarIcono.setFont(new Font("Tahoma", Font.BOLD, 50));
		btnAgregarIcono.setForeground(Color.WHITE);
		btnAgregarIcono.setBackground(new Color(0, 90, 181));
		btnAgregarIcono.setBounds(87, 177, 83, 70);
		btnAgregarIcono.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Agregar(idUsuarioActivo).setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnAgregarIcono);
		
		// Botón Propiedades (Texto)
		JButton btnPropiedades = new JButton("Propiedades");
		btnPropiedades.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnPropiedades.setHorizontalAlignment(SwingConstants.LEFT);
		btnPropiedades.setForeground(Color.WHITE);
		btnPropiedades.setBackground(new Color(245, 153, 26));
		btnPropiedades.setBounds(165, 337, 180, 70);
		btnPropiedades.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Propiedades(idUsuarioActivo).setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnPropiedades);
		
		// Botón Vehículos (Texto)
		JButton btnVehiculos = new JButton("Vehículos");
		btnVehiculos.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnVehiculos.setForeground(Color.WHITE);
		btnVehiculos.setBackground(new Color(104, 183, 91));
		btnVehiculos.setBounds(165, 497, 180, 70);
		btnVehiculos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Vehiculos(idUsuarioActivo).setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnVehiculos);
		
		// Botón Propiedades (Icono)
		JButton btnPropiedadesIcono = new JButton("");
		btnPropiedadesIcono.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\PMP.jpg"));
		btnPropiedadesIcono.setForeground(Color.WHITE);
		btnPropiedadesIcono.setBackground(new Color(255, 128, 0));
		btnPropiedadesIcono.setBounds(87, 337, 83, 70);
		btnPropiedadesIcono.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Propiedades(idUsuarioActivo).setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnPropiedadesIcono);
		
		// Botón Vehículos (Icono)
		JButton btnVehiculosIcono = new JButton("");
		btnVehiculosIcono.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\VMP.jpg"));
		btnVehiculosIcono.setForeground(Color.WHITE);
		btnVehiculosIcono.setBackground(new Color(0, 128, 0));
		btnVehiculosIcono.setBounds(87, 497, 83, 70);
		btnVehiculosIcono.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Vehiculos(idUsuarioActivo).setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnVehiculosIcono);
		
		// Botón Cerrar Sesión
		JButton btnCerrarSesion = new JButton("Cerrar Sesión");
		btnCerrarSesion.setForeground(Color.WHITE);
		btnCerrarSesion.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnCerrarSesion.setBackground(new Color(200, 0, 0));
		btnCerrarSesion.setBounds(87, 600, 258, 70);
		btnCerrarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new InicioSesion().setVisible(true);
				MenuPrincipal.this.dispose();
			}
		});
		panelPrincipal.add(btnCerrarSesion);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(25, 25, 112));
		panel.setBounds(0, 0, 446, 155);
		panelPrincipal.add(panel);
	}
	
	/** Carga el conteo de propiedades y vehículos del usuario activo. */
	private void cargarResumen() {
		int numPropiedades = 0;
		int numVehiculos = 0;
		
		String sqlProp = "SELECT COUNT(*) FROM propiedad WHERE idUsuario_fk = ?";
		String sqlVehic = "SELECT COUNT(*) FROM vehiculo WHERE idUsuario_fk = ?";
		
		try (Connection con = conector.conectar()) {
			
			if (con == null) {
				JOptionPane.showMessageDialog(this, "Error de conexión al cargar resumen.");
				return;
			}

			// Contar Propiedades
			try (PreparedStatement psProp = con.prepareStatement(sqlProp)) {
				psProp.setInt(1, idUsuarioActivo);
				try (ResultSet rsProp = psProp.executeQuery()) {
					if (rsProp.next()) {
						numPropiedades = rsProp.getInt(1);
					}
				}
			}
			
			// Contar Vehículos
			try (PreparedStatement psVehic = con.prepareStatement(sqlVehic)) {
				psVehic.setInt(1, idUsuarioActivo);
				try (ResultSet rsVehic = psVehic.executeQuery()) {
					if (rsVehic.next()) {
						numVehiculos = rsVehic.getInt(1);
					}
				}
			}
			
			// Actualizar los JLabels
			lblTotalPropiedades.setText("Propiedades Registradas: " + numPropiedades);
			lblTotalVehiculos.setText("Vehículos Registrados: " + numVehiculos);

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar el resumen: " + e.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}
	}
}