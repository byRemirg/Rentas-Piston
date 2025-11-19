package RentasPistón;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JDialog;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.awt.Color;
import javax.swing.border.LineBorder;

public class Agregar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane; 
	private ConexionMySQL conector;
	
	private int idUsuarioActivo;

    private final Color COLOR_HEADER_FONDO = new Color(25, 25, 112);
    private final Color COLOR_FONDO_PRINCIPAL = new Color(245, 245, 245);
    private final Color COLOR_TEXTO_PRINCIPAL = new Color(44, 62, 80);

    private final int BUTTON_SIZE = 150;
    private final int REGRESAR_SIZE = 70;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Agregar frame = new Agregar(1);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Agregar(int idUsuario) {
		this.idUsuarioActivo = idUsuario;
		conector = new ConexionMySQL();
		
		initComponents();
	}

    private void initComponents() {
		// Configuración de la ventana
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Logo.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 750); 
		
		contentPane = new JPanel();
		contentPane.setBackground(COLOR_FONDO_PRINCIPAL); 
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null); 
		
        // 1. ENCABEZADO SUPERIOR (Banner de color)
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(COLOR_HEADER_FONDO); 
		headerPanel.setBounds(0, 0, 450, 80);
		headerPanel.setLayout(null);
		contentPane.add(headerPanel);
		
		JLabel lblRentasPistn = new JLabel("Rentas Pistón");
		lblRentasPistn.setBounds(10, 20, 430, 40);
		lblRentasPistn.setHorizontalAlignment(SwingConstants.CENTER);
		lblRentasPistn.setForeground(Color.WHITE);
		lblRentasPistn.setFont(new Font("Tahoma", Font.BOLD, 30)); 
		headerPanel.add(lblRentasPistn);
		
        // 2. BOTONES Y ETIQUETAS
        
        // Botón Regresar
        JButton btnRegresar = new JButton("");
		btnRegresar.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Regresar.jpg"));
		btnRegresar.setBounds(10, 95, REGRESAR_SIZE, REGRESAR_SIZE); 
		btnRegresar.setBorder(new LineBorder(new Color(192, 192, 192))); 
		btnRegresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new MenuPrincipal(idUsuarioActivo).setVisible(true);
				Agregar.this.dispose();
			}
		});
		contentPane.add(btnRegresar);
        
        // Etiqueta Propiedad
		JLabel lblPropiedadTitulo = new JLabel("AGREGAR PROPIEDAD"); 
		lblPropiedadTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblPropiedadTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblPropiedadTitulo.setForeground(COLOR_TEXTO_PRINCIPAL); 
		lblPropiedadTitulo.setBounds(10, 190, 416, 25);
		contentPane.add(lblPropiedadTitulo);
		
        // Botón Propiedad
		JButton btnPropiedad = new JButton(""); 
		btnPropiedad.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\IconoPropiedad.jpg"));
		btnPropiedad.setBounds(150, 220, BUTTON_SIZE, BUTTON_SIZE); 
        btnPropiedad.setBorder(new LineBorder(new Color(192, 192, 192)));
		contentPane.add(btnPropiedad);
        
        // Etiqueta Vehículo
		JLabel lblVehiculoTitulo = new JLabel("AGREGAR VEHÍCULO"); 
		lblVehiculoTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblVehiculoTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblVehiculoTitulo.setForeground(COLOR_TEXTO_PRINCIPAL); 
		lblVehiculoTitulo.setBounds(10, 440, 416, 25);
		contentPane.add(lblVehiculoTitulo);
		
        // Botón Vehículo
		JButton btnVehiculo = new JButton(""); 
		btnVehiculo.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\IconoVehiculo.jpg"));
		btnVehiculo.setBounds(150, 470, BUTTON_SIZE, BUTTON_SIZE); 
        btnVehiculo.setBorder(new LineBorder(new Color(192, 192, 192)));
		contentPane.add(btnVehiculo);
		
		// 3. LÓGICA DE LISTENERS
		
		// Lógica del botón Propiedad
		btnPropiedad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JPanel panelDialogo = new JPanel(new GridLayout(4, 2, 10, 10));
				panelDialogo.setBackground(Color.WHITE); 
                panelDialogo.setBorder(new EmptyBorder(10, 10, 10, 10));
				
				JTextField txtArrendatario = new JTextField();
				JTextField txtTelefono = new JTextField();
				JTextField txtDireccion = new JTextField();
				JTextField txtRenta = new JTextField();
				
                panelDialogo.add(createDialogLabel("Arrendatario:")); panelDialogo.add(createStyledTextField(txtArrendatario));
                panelDialogo.add(createDialogLabel("Número de teléfono:")); panelDialogo.add(createStyledTextField(txtTelefono));
                panelDialogo.add(createDialogLabel("Dirección:")); panelDialogo.add(createStyledTextField(txtDireccion));
                panelDialogo.add(createDialogLabel("Renta:")); panelDialogo.add(createStyledTextField(txtRenta));
				
				Object[] options = {"Guardar", "Cancelar"};
				JOptionPane optionPane = new JOptionPane(panelDialogo,
						JOptionPane.PLAIN_MESSAGE,
						JOptionPane.OK_CANCEL_OPTION,
						null,
						options,
						options[0]);

				JDialog dialog = new JDialog(Agregar.this, "Ingresar Información de Propiedad", true);
				dialog.setContentPane(optionPane);
				dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

				optionPane.addPropertyChangeListener(new PropertyChangeListener() {
					public void propertyChange(PropertyChangeEvent e) {
						String prop = e.getPropertyName();

						if (dialog.isVisible() && (e.getSource() == optionPane) && (prop.equals(JOptionPane.VALUE_PROPERTY))) {
							Object value = optionPane.getValue();
							
							if (value == JOptionPane.UNINITIALIZED_VALUE) return;

							if (value.equals(options[0])) {
								
								String arrendatario = txtArrendatario.getText().trim();
								String telefonoStr = txtTelefono.getText().trim();
								String direccion = txtDireccion.getText().trim();
								String rentaStr = txtRenta.getText().trim();

								// Validaciones de formato y longitud
								if (arrendatario.isEmpty() || telefonoStr.isEmpty() || direccion.isEmpty() || rentaStr.isEmpty()) {
									JOptionPane.showMessageDialog(dialog, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								if (telefonoStr.length() != 10) {
									JOptionPane.showMessageDialog(dialog, "Error: El número de teléfono debe tener exactamente 10 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								if (!esNombreValido(arrendatario)) {
									JOptionPane.showMessageDialog(dialog, "Error en 'Arrendatario':\nDebe ser Nombre y Apellido y empezar con mayúscula.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								String regexDireccion = "^(Calle |Avenida ).+ #\\d+$";
								if (!direccion.matches(regexDireccion)) {
									JOptionPane.showMessageDialog(dialog, "Error en 'Dirección'. Ejemplo: Calle Ejemplo #1234", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								// Fin Validaciones

								Connection con = null;
								PreparedStatement ps = null;
								try {
									long telefono = Long.parseLong(telefonoStr);
									int renta = Integer.parseInt(rentaStr);
									
									if (renta > 99999) {
										JOptionPane.showMessageDialog(dialog, "Error: La 'Renta' no puede ser mayor a 99,999.", "Valor Fuera de Rango", JOptionPane.ERROR_MESSAGE);
										optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
										return;
									}

									// Inserción en la base de datos
									String sql = "INSERT INTO propiedad (Arrendatario, Telefono, Direccion, Renta, idUsuario_fk) VALUES (?, ?, ?, ?, ?)";
									con = conector.conectar();
									ps = con.prepareStatement(sql);
									ps.setString(1, arrendatario);
									ps.setLong(2, telefono);
									ps.setString(3, direccion);
									ps.setInt(4, renta);
									ps.setInt(5, idUsuarioActivo);
									
									int rowsAffected = ps.executeUpdate();

									if (rowsAffected > 0) {
										dialog.dispose();
										JOptionPane.showMessageDialog(Agregar.this, "¡Propiedad registrada exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
									} else {
										JOptionPane.showMessageDialog(dialog, "No se pudo registrar la propiedad.", "Error", JOptionPane.ERROR_MESSAGE);
										optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									}
								} catch (NumberFormatException nfe) {
									JOptionPane.showMessageDialog(dialog, "Error: 'Teléfono' y 'Renta' deben ser solo números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
								} catch (SQLException ex) {
									if (ex.getErrorCode() == 1062) {
										JOptionPane.showMessageDialog(dialog, "Error: El teléfono ya existe.", "Dato Duplicado", JOptionPane.ERROR_MESSAGE);
									} else {
										JOptionPane.showMessageDialog(dialog, "Error al guardar en la base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
									}
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
								} finally {
									try {
										if (ps != null) ps.close();
										if (con != null) con.close();
									} catch (SQLException ex) {
										ex.printStackTrace();
									}
								}
							} else {
								dialog.dispose();
							}
						}
					}
				});
				
				dialog.pack();
				dialog.setLocationRelativeTo(Agregar.this);
				dialog.setVisible(true);
			}
		});
		
		// Lógica del botón Vehículo
		btnVehiculo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JPanel panelDialogo = new JPanel(new GridLayout(6, 2, 10, 10)); 
				panelDialogo.setBackground(Color.WHITE);
                panelDialogo.setBorder(new EmptyBorder(10, 10, 10, 10));
				
				JTextField txtChofer = new JTextField();
				JTextField txtTelefono = new JTextField();
				JTextField txtPlacas = new JTextField();
				JTextField txtPermiso = new JTextField();
				JTextField txtSitio = new JTextField();
				JTextField txtRenta = new JTextField();

				panelDialogo.add(createDialogLabel("Chofer:")); panelDialogo.add(createStyledTextField(txtChofer));
				panelDialogo.add(createDialogLabel("Número de teléfono:")); panelDialogo.add(createStyledTextField(txtTelefono));
				panelDialogo.add(createDialogLabel("Placas:")); panelDialogo.add(createStyledTextField(txtPlacas));
				panelDialogo.add(createDialogLabel("Permiso:")); panelDialogo.add(createStyledTextField(txtPermiso));
				panelDialogo.add(createDialogLabel("Sitio:")); panelDialogo.add(createStyledTextField(txtSitio));
				panelDialogo.add(createDialogLabel("Renta:")); panelDialogo.add(createStyledTextField(txtRenta));

				Object[] options = {"Guardar", "Cancelar"};
				JOptionPane optionPane = new JOptionPane(panelDialogo,
						JOptionPane.PLAIN_MESSAGE,
						JOptionPane.OK_CANCEL_OPTION,
						null,
						options,
						options[0]);

				JDialog dialog = new JDialog(Agregar.this, "Ingresar Información de Vehículo", true);
				dialog.setContentPane(optionPane);
				dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

				optionPane.addPropertyChangeListener(new PropertyChangeListener() {
					public void propertyChange(PropertyChangeEvent e) {
						String prop = e.getPropertyName();

						if (dialog.isVisible() && (e.getSource() == optionPane) && (prop.equals(JOptionPane.VALUE_PROPERTY))) {
							Object value = optionPane.getValue();

							if (value == JOptionPane.UNINITIALIZED_VALUE) return;

							if (value.equals(options[0])) {
								
								String chofer = txtChofer.getText().trim();
								String telefonoStr = txtTelefono.getText().trim();
								String placas = txtPlacas.getText().trim();
								String permisoStr = txtPermiso.getText().trim();
								String sitioStr = txtSitio.getText().trim();
								String rentaStr = txtRenta.getText().trim();

								// Validaciones iniciales
								if (chofer.isEmpty() || telefonoStr.isEmpty() || placas.isEmpty() || permisoStr.isEmpty() || sitioStr.isEmpty() || rentaStr.isEmpty()) {
									JOptionPane.showMessageDialog(dialog, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								if (telefonoStr.length() != 10) {
									JOptionPane.showMessageDialog(dialog, "Error: El número de teléfono debe tener 10 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								if (!esNombreValido(chofer)) {
									JOptionPane.showMessageDialog(dialog, "Error en 'Chofer': debe ser Nombre y Apellido y empezar con mayúscula.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									return;
								}
								// Fin Validaciones iniciales

								Connection con = null;
								PreparedStatement ps = null;
								try {
									long telefono = Long.parseLong(telefonoStr);
									int permiso = Integer.parseInt(permisoStr);
									int sitio = Integer.parseInt(sitioStr);
									int renta = Integer.parseInt(rentaStr);

									// Validación de rango de números
									if (permiso > 999 || sitio > 999 || renta > 99999) {
										JOptionPane.showMessageDialog(dialog, "Error: El Permiso, Sitio o Renta superan el límite (999 o 99,999).", "Valor Fuera de Rango", JOptionPane.ERROR_MESSAGE);
										optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
										return;
									}
									// Fin validación de rango

									// Inserción en la base de datos
									String sql = "INSERT INTO vehiculo (Chofer, Telefono, Placas, Permiso, Sitio, Renta, idUsuario_fk) VALUES (?, ?, ?, ?, ?, ?, ?)";
									con = conector.conectar();
									ps = con.prepareStatement(sql);
									ps.setString(1, chofer);
									ps.setLong(2, telefono);
									ps.setString(3, placas);
									ps.setInt(4, permiso);
									ps.setInt(5, sitio);
									ps.setInt(6, renta);
									ps.setInt(7, idUsuarioActivo);
									
									int rowsAffected = ps.executeUpdate();

									if (rowsAffected > 0) {
										dialog.dispose();
										JOptionPane.showMessageDialog(Agregar.this, "¡Vehículo registrado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
									} else {
										JOptionPane.showMessageDialog(dialog, "No se pudo registrar el vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
										optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
									}
								} catch (NumberFormatException nfe) {
									JOptionPane.showMessageDialog(dialog, "Error: Campos numéricos deben ser solo números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
								} catch (SQLException ex) {
									if (ex.getErrorCode() == 1062) {
										JOptionPane.showMessageDialog(dialog, "Error: Las Placas, Permiso o Teléfono ya existen.", "Dato Duplicado", JOptionPane.ERROR_MESSAGE);
									} else {
										JOptionPane.showMessageDialog(dialog, "Error al guardar en la base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
									}
									optionPane.setValue(JOptionPane.UNINITIALIZED_VALUE);
								} finally {
									try {
										if (ps != null) ps.close();
										if (con != null) con.close();
									} catch (SQLException ex) {
										ex.printStackTrace();
									}
								}
							} else {
								dialog.dispose();
							}
						}
					}
				});
				
				dialog.pack();
				dialog.setLocationRelativeTo(Agregar.this);
				dialog.setVisible(true);
			}
		});
	}
	
	/** Crea un JLabel estilizado para usar dentro de los diálogos. */
	private JLabel createDialogLabel(String text) {
		JLabel label = new JLabel(text);
		label.setFont(new Font("Tahoma", Font.BOLD, 14));
		label.setForeground(COLOR_TEXTO_PRINCIPAL); 
		return label;
	}

    /** Aplica estilo de borde a los JTextField para parecerse a RegistrarProducto. */
    private JTextField createStyledTextField(JTextField field) {
        field.setFont(new Font("Tahoma", Font.PLAIN, 14));
        field.setBorder(new LineBorder(new Color(192, 192, 192)));
        return field;
    }
	
	/** Valida que el nombre cumpla con el formato. */
	private boolean esNombreValido(String nombre) {
		if (nombre == null || nombre.isEmpty() || nombre.matches(".*\\d.*")) {
			return false;
		}
		
		String[] palabras = nombre.split("\\s+");
		if (palabras.length < 2) {
			return false;
		}
		
		for (String palabra : palabras) {
			if (palabra.isEmpty()) continue;
			if (!Character.isUpperCase(palabra.charAt(0))) {
				return false;
			}
		}
		
		return true;
	}
}