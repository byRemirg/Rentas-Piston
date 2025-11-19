package RentasPistón;

import java.awt.EventQueue;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.GridLayout;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.DefaultTableCellRenderer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.awt.Color;
import java.util.Objects;

public class Vehiculos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaVehiculos;
	private final ConexionMySQL conector;
	private JLabel lblContador;
	
	private final int idUsuarioActivo;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				new Vehiculos(1).setVisible(true); 
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Vehiculos(int idUsuario) {
		this.idUsuarioActivo = idUsuario;
		this.conector = new ConexionMySQL();
		
		setupVentana();
		setupComponentes();
		
		cargarVehiculos();
	}

	private void setupVentana() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Logo.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	}
	
	private void setupComponentes() {
		JLabel lblRentasPistn = new JLabel("Rentas Pistón");
		lblRentasPistn.setForeground(new Color(255, 255, 255));
		lblRentasPistn.setHorizontalAlignment(SwingConstants.CENTER);
		lblRentasPistn.setFont(new Font("Tahoma", Font.BOLD, 50));
		lblRentasPistn.setBounds(10, 10, 416, 66);
		contentPane.add(lblRentasPistn);

		lblContador = new JLabel("Vehículos: 0");
		lblContador.setForeground(new Color(255, 255, 255));
		lblContador.setHorizontalAlignment(SwingConstants.CENTER);
		lblContador.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblContador.setBounds(10, 86, 416, 42);
		contentPane.add(lblContador);
		
		JButton btnRegresar = new JButton("");
		btnRegresar.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Regresar.jpg"));
		btnRegresar.setBounds(10, 138, 70, 70);
		btnRegresar.addActionListener(e -> { new MenuPrincipal(idUsuarioActivo).setVisible(true); dispose(); });
		contentPane.add(btnRegresar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 218, 416, 485);
		contentPane.add(scrollPane);
		
		tablaVehiculos = new JTable();
		tablaVehiculos.setDefaultEditor(Object.class, null); 
		tablaVehiculos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		scrollPane.setViewportView(tablaVehiculos);
		
		JButton btnEliminar = new JButton("");
		btnEliminar.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Eliminar.jpg"));
		btnEliminar.setBounds(356, 138, 70, 70);
		btnEliminar.addActionListener(this::handleEliminarAction);
		contentPane.add(btnEliminar);
		
		JButton btnEditar = new JButton("");
		btnEditar.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Editar.jpg"));
		btnEditar.setBounds(276, 138, 70, 70);
		btnEditar.addActionListener(this::handleEditarAction);
		contentPane.add(btnEditar);
		
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(25, 25, 112));
		panelHeader.setBounds(0, 0, 446, 133);
		contentPane.add(panelHeader);
	}
	
	private void handleEliminarAction(ActionEvent e) {
		int filaSeleccionada = tablaVehiculos.getSelectedRow();
		if (filaSeleccionada == -1) {
			JOptionPane.showMessageDialog(contentPane, "Selecciona el vehículo que deseas eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		int idVehiculoAEliminar = (int) tablaVehiculos.getModel().getValueAt(filaSeleccionada, 0);

		int confirmacion = JOptionPane.showConfirmDialog(contentPane,
			"¿Estás seguro de que deseas eliminar el vehículo seleccionado?",
			"Confirmar Eliminación",
			JOptionPane.YES_NO_OPTION,
			JOptionPane.QUESTION_MESSAGE);

		if (confirmacion == JOptionPane.YES_OPTION) {
			final String SQL = "DELETE FROM vehiculo WHERE idVehiculo = ? AND idUsuario_fk = ?";

			try (Connection conn = conector.conectar();
				 PreparedStatement sentencia = conn != null ? conn.prepareStatement(SQL) : null)
			{
				if (conn == null) {
					JOptionPane.showMessageDialog(contentPane, "Error de conexión.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				sentencia.setInt(1, idVehiculoAEliminar);
				sentencia.setInt(2, idUsuarioActivo);

				if (sentencia.executeUpdate() > 0) {
					JOptionPane.showMessageDialog(contentPane, "Vehículo eliminado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					cargarVehiculos();
				} else {
					JOptionPane.showMessageDialog(contentPane, "No se pudo eliminar el vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			} catch (SQLException ex) {
				JOptionPane.showMessageDialog(contentPane, "Error de base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
				ex.printStackTrace();
			}
		}
	}
	
	private void handleEditarAction(ActionEvent e) {
		int filaSeleccionada = tablaVehiculos.getSelectedRow();
		if (filaSeleccionada == -1) {
			JOptionPane.showMessageDialog(contentPane, "Selecciona el vehículo que deseas editar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
			return;
		}

		DefaultTableModel modelo = (DefaultTableModel) tablaVehiculos.getModel();
		
		int idVehiculoAEditar = (int) modelo.getValueAt(filaSeleccionada, 0); 
		String choferActual = (String) modelo.getValueAt(filaSeleccionada, 1);
		long telefonoActual = (long) modelo.getValueAt(filaSeleccionada, 2);
		String placasActual = (String) modelo.getValueAt(filaSeleccionada, 3);
		int permisoActual = (int) modelo.getValueAt(filaSeleccionada, 4);
		int sitioActual = (int) modelo.getValueAt(filaSeleccionada, 5);
		int rentaActual = (int) modelo.getValueAt(filaSeleccionada, 6);

		JPanel panelEdicion = new JPanel(new GridLayout(6, 2, 5, 5));
		
		JTextField txtChofer = new JTextField(choferActual);
		JTextField txtTelefono = new JTextField(String.valueOf(telefonoActual));
		JTextField txtPlacas = new JTextField(placasActual);
		JTextField txtPermiso = new JTextField(String.valueOf(permisoActual));
		JTextField txtSitio = new JTextField(String.valueOf(sitioActual));
		JTextField txtRenta = new JTextField(String.valueOf(rentaActual));

		panelEdicion.add(new JLabel("Chofer:")); panelEdicion.add(txtChofer);
		panelEdicion.add(new JLabel("Teléfono:")); panelEdicion.add(txtTelefono);
		panelEdicion.add(new JLabel("Placas:")); panelEdicion.add(txtPlacas);
		panelEdicion.add(new JLabel("Permiso:")); panelEdicion.add(txtPermiso);
		panelEdicion.add(new JLabel("Sitio:")); panelEdicion.add(txtSitio);
		panelEdicion.add(new JLabel("Renta:")); panelEdicion.add(txtRenta);

		int resultado = JOptionPane.showConfirmDialog(null, panelEdicion, 
			"Editar Vehículo", 
			JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (resultado == JOptionPane.OK_OPTION) {
			String nuevoChofer = txtChofer.getText().trim();
            String nuevoTelefonoStr = txtTelefono.getText().trim();
            String nuevasPlacas = txtPlacas.getText().trim();
            String nuevoPermisoStr = txtPermiso.getText().trim();
            String nuevoSitioStr = txtSitio.getText().trim();
            String nuevaRentaStr = txtRenta.getText().trim();
            
            // --- INICIO: VALIDACIONES DE AGREGAR ---
            if (nuevoChofer.isEmpty() || nuevoTelefonoStr.isEmpty() || nuevasPlacas.isEmpty() || 
                nuevoPermisoStr.isEmpty() || nuevoSitioStr.isEmpty() || nuevaRentaStr.isEmpty()) {
                JOptionPane.showMessageDialog(contentPane, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (nuevoTelefonoStr.length() != 10) {
                JOptionPane.showMessageDialog(contentPane, "Error: El número de teléfono debe tener 10 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!esNombreValido(nuevoChofer)) {
                JOptionPane.showMessageDialog(contentPane, "Error en 'Chofer': debe ser Nombre y Apellido y empezar con mayúscula.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // --- FIN: VALIDACIONES DE AGREGAR ---

			long nuevoTelefono;
			int nuevoPermiso;
			int nuevoSitio;
			int nuevaRenta;
			final String SQL = "UPDATE vehiculo SET Chofer = ?, Telefono = ?, Placas = ?, Permiso = ?, Sitio = ?, Renta = ? " +
								 "WHERE idVehiculo = ? AND idUsuario_fk = ?";

			try (Connection conn = conector.conectar();
				 PreparedStatement sentencia = conn != null ? conn.prepareStatement(SQL) : null)
			{
				nuevoTelefono = Long.parseLong(nuevoTelefonoStr);
				nuevoPermiso = Integer.parseInt(nuevoPermisoStr);
				nuevoSitio = Integer.parseInt(nuevoSitioStr);
				nuevaRenta = Integer.parseInt(nuevaRentaStr);
				
                // Validación de rango
                if (nuevoPermiso > 999 || nuevoSitio > 999 || nuevaRenta > 99999) {
                    JOptionPane.showMessageDialog(contentPane, "Error: El Permiso, Sitio o Renta superan el límite.", "Valor Fuera de Rango", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
				if (conn == null) {
					JOptionPane.showMessageDialog(contentPane, "Error de conexión.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				sentencia.setString(1, nuevoChofer);
				sentencia.setLong(2, nuevoTelefono);
				sentencia.setString(3, nuevasPlacas);
				sentencia.setInt(4, nuevoPermiso);
				sentencia.setInt(5, nuevoSitio);
				sentencia.setInt(6, nuevaRenta);
				sentencia.setInt(7, idVehiculoAEditar); 
				sentencia.setInt(8, idUsuarioActivo); 

				if (sentencia.executeUpdate() > 0) {
					JOptionPane.showMessageDialog(contentPane, "Vehículo actualizado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					cargarVehiculos();
				} else {
					JOptionPane.showMessageDialog(contentPane, "No se pudo actualizar el vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
				}

			} catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(contentPane, "Error en el formato del teléfono, permiso, sitio o renta.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                // Manejo de duplicados (código 1062)
                if (ex.getErrorCode() == 1062) {
                    JOptionPane.showMessageDialog(contentPane, "Error: Las Placas o Teléfono ya están registrados.", "Dato Duplicado", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(contentPane, "Error de base de datos durante el UPDATE: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
                }
				ex.printStackTrace();
			}
		}
	}
	
	/** Consulta la DB y carga los vehículos del usuario activo en la tabla. */
	private void cargarVehiculos() {
		DefaultTableModel modeloTabla = new DefaultTableModel();
		modeloTabla.addColumn("ID");
		modeloTabla.addColumn("Chofer"); 
		modeloTabla.addColumn("Teléfono");
		modeloTabla.addColumn("Placas");
		modeloTabla.addColumn("Permiso");
		modeloTabla.addColumn("Sitio");
		modeloTabla.addColumn("Renta");

		int contador = 0;
		final String SQL = "SELECT idVehiculo, Chofer, Telefono, Placas, Permiso, Sitio, Renta FROM vehiculo WHERE idUsuario_fk = ?";

		try (Connection conn = conector.conectar();
			 PreparedStatement sentencia = conn != null ? conn.prepareStatement(SQL) : null)
		{
			if (conn == null) {
				JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos.");
				return;
			}
			
			sentencia.setInt(1, idUsuarioActivo);
			try (ResultSet resultadoConsulta = sentencia.executeQuery()) {
				while (resultadoConsulta.next()) {
					Object[] fila = new Object[7];
					fila[0] = resultadoConsulta.getInt("idVehiculo");
					fila[1] = resultadoConsulta.getString("Chofer");
					fila[2] = resultadoConsulta.getLong("Telefono");
					fila[3] = resultadoConsulta.getString("Placas");
					fila[4] = resultadoConsulta.getInt("Permiso");
					fila[5] = resultadoConsulta.getInt("Sitio");
					fila[6] = resultadoConsulta.getInt("Renta");
					
					modeloTabla.addRow(fila);
					contador++;
				}
			}

			tablaVehiculos.setModel(modeloTabla);
			
			// Formatear la columna Renta con el símbolo $
			tablaVehiculos.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
				
				private static final long serialVersionUID = 1L; 

				public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
					Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
					((DefaultTableCellRenderer)c).setHorizontalAlignment(SwingConstants.RIGHT); 
					if (value instanceof Number) {
						setText("$" + value.toString());
					}
					return c;
				}
			});
			
			ajustarAnchosColumna(tablaVehiculos);
			ocultarColumnaID(tablaVehiculos); 
			
			lblContador.setText("Vehículos: " + contador);

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar los datos de vehículos: " + e.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}
	}
	
	/** Oculta la columna del ID (columna 0) para el usuario. */
	private void ocultarColumnaID(JTable tabla) {
		TableColumn columnaID = tabla.getColumnModel().getColumn(0);
		columnaID.setMinWidth(0);
		columnaID.setMaxWidth(0);
		columnaID.setPreferredWidth(0);
		columnaID.setResizable(false);
	}
	
	/** Ajusta el ancho de las columnas visibles de la tabla. */
	private void ajustarAnchosColumna(JTable tabla) {
		for (int indiceColumna = 1; indiceColumna < tabla.getColumnCount(); indiceColumna++) { 
			TableColumn columnaTabla = tabla.getColumnModel().getColumn(indiceColumna);
			int anchoPreferido = 0;

			TableCellRenderer renderizadorHeader = columnaTabla.getHeaderRenderer();
			renderizadorHeader = Objects.requireNonNullElseGet(renderizadorHeader, tabla.getTableHeader()::getDefaultRenderer);
			
			Component compHeader = renderizadorHeader.getTableCellRendererComponent(
					tabla, columnaTabla.getHeaderValue(), false, false, 0, indiceColumna);
			anchoPreferido = compHeader.getPreferredSize().width;

			for (int row = 0; row < tabla.getRowCount(); row++) {
				TableCellRenderer renderizadorCelda = tabla.getCellRenderer(row, indiceColumna);
				Component componenteCelda = tabla.prepareRenderer(renderizadorCelda, row, indiceColumna);
				anchoPreferido = Math.max(anchoPreferido, componenteCelda.getPreferredSize().width);
			}

			columnaTabla.setPreferredWidth(anchoPreferido + 15);
		}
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