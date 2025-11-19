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

public class Propiedades extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaPropiedades;
	private final ConexionMySQL conector;
	private JLabel lblContador;
	
	private final int idUsuarioActivo;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				new Propiedades(1).setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Propiedades(int idUsuario) {
		this.idUsuarioActivo = idUsuario;
		conector = new ConexionMySQL();
		
		setupVentana();
		setupComponentes();
		cargarPropiedades();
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
		
		lblContador = new JLabel("Propiedades: 0");
		lblContador.setForeground(Color.WHITE);
		lblContador.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblContador.setHorizontalAlignment(SwingConstants.CENTER);
		lblContador.setBounds(10, 86, 416, 42);
		contentPane.add(lblContador);
		
		JLabel lblRentasPistn = new JLabel("Rentas Pistón");
		lblRentasPistn.setForeground(Color.WHITE);
		lblRentasPistn.setHorizontalAlignment(SwingConstants.CENTER);
		lblRentasPistn.setFont(new Font("Tahoma", Font.BOLD, 50));
		lblRentasPistn.setBounds(10, 10, 416, 66);
		contentPane.add(lblRentasPistn);
		// Header Panel
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(new Color(25, 25, 112));
		headerPanel.setBounds(0, 0, 446, 133);
		contentPane.add(headerPanel);
		
		// Botones
		JButton btnRegresar = new JButton("");
		btnRegresar.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Rentas Pistón\\Regresar.jpg"));
		btnRegresar.setBounds(10, 138, 70, 70);
		btnRegresar.addActionListener(e -> { new MenuPrincipal(idUsuarioActivo).setVisible(true); dispose(); });
		contentPane.add(btnRegresar);
		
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
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 218, 416, 485);
		contentPane.add(scrollPane);
		
		tablaPropiedades = new JTable(); 
		tablaPropiedades.setDefaultEditor(Object.class, null);
		tablaPropiedades.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		scrollPane.setViewportView(tablaPropiedades);
	}
	
	private void handleEliminarAction(ActionEvent e) {
		int filaSeleccionada = tablaPropiedades.getSelectedRow();
		if (filaSeleccionada == -1) {
			JOptionPane.showMessageDialog(contentPane, "Por favor, selecciona la propiedad que deseas eliminar.", "Error", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		int idPropiedad = (int) tablaPropiedades.getModel().getValueAt(filaSeleccionada, 0);
		
		int confirmacion = JOptionPane.showConfirmDialog(contentPane,
			"¿Estás seguro de que deseas eliminar la propiedad seleccionada?",
			"Confirmar Eliminación",
			JOptionPane.YES_NO_OPTION,
			JOptionPane.QUESTION_MESSAGE);

		if (confirmacion == JOptionPane.YES_OPTION) {
			final String SQL = "DELETE FROM propiedad WHERE idPropiedad = ? AND idUsuario_fk = ?";

			try (Connection con = conector.conectar();
				 PreparedStatement ps = con != null ? con.prepareStatement(SQL) : null)
			{
				if (con == null) {
					JOptionPane.showMessageDialog(contentPane, "Error de conexión.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				ps.setInt(1, idPropiedad);
				ps.setInt(2, idUsuarioActivo);

				if (ps.executeUpdate() > 0) {
					JOptionPane.showMessageDialog(contentPane, "Propiedad eliminada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					cargarPropiedades();
				} else {
					JOptionPane.showMessageDialog(contentPane, "No se pudo eliminar la propiedad.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			} catch (SQLException ex) {
				JOptionPane.showMessageDialog(contentPane, "Error de base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
				ex.printStackTrace();
			}
		}
	}
	
	private void handleEditarAction(ActionEvent e) {
		int filaSeleccionada = tablaPropiedades.getSelectedRow();
		if (filaSeleccionada == -1) {
			JOptionPane.showMessageDialog(contentPane, "Por favor, selecciona la propiedad que deseas editar.", "Error", JOptionPane.WARNING_MESSAGE);
			return;
		}

		DefaultTableModel model = (DefaultTableModel) tablaPropiedades.getModel();
		
		int idPropiedad = (int) model.getValueAt(filaSeleccionada, 0);
		String arrendatarioActual = (String) model.getValueAt(filaSeleccionada, 1);
		long telefonoActual = (long) model.getValueAt(filaSeleccionada, 2);
		String direccionActual = (String) model.getValueAt(filaSeleccionada, 3);
		int rentaActual = (int) model.getValueAt(filaSeleccionada, 4);

		JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
		
		JTextField txtArrendatario = new JTextField(arrendatarioActual);
		JTextField txtTelefono = new JTextField(String.valueOf(telefonoActual));
		JTextField txtDireccion = new JTextField(direccionActual);
		JTextField txtRenta = new JTextField(String.valueOf(rentaActual));

		panel.add(new JLabel("Arrendatario:")); panel.add(txtArrendatario);
		panel.add(new JLabel("Teléfono:")); panel.add(txtTelefono);
		panel.add(new JLabel("Dirección:")); panel.add(txtDireccion);
		panel.add(new JLabel("Renta:")); panel.add(txtRenta);

		int result = JOptionPane.showConfirmDialog(null, panel, 
			"Editar Propiedad",
			JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (result == JOptionPane.OK_OPTION) {
			String nuevoArrendatario = txtArrendatario.getText().trim();
			String nuevoTelefonoStr = txtTelefono.getText().trim();
			String nuevaDireccion = txtDireccion.getText().trim();
			String nuevaRentaStr = txtRenta.getText().trim();

			// --- INICIO: VALIDACIONES DE AGREGAR ---
            if (nuevoArrendatario.isEmpty() || nuevoTelefonoStr.isEmpty() || nuevaDireccion.isEmpty() || nuevaRentaStr.isEmpty()) {
                JOptionPane.showMessageDialog(contentPane, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (nuevoTelefonoStr.length() != 10) {
                JOptionPane.showMessageDialog(contentPane, "Error: El número de teléfono debe tener exactamente 10 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!esNombreValido(nuevoArrendatario)) {
                JOptionPane.showMessageDialog(contentPane, "Error en 'Arrendatario':\nDebe ser Nombre y Apellido y empezar con mayúscula.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            final String REGEX_DIRECCION = "^(Calle |Avenida ).+ #\\d+$";
            if (!nuevaDireccion.matches(REGEX_DIRECCION)) {
                JOptionPane.showMessageDialog(contentPane, "Error en 'Dirección'. Ejemplo: Calle Ejemplo #1234", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // --- FIN: VALIDACIONES DE AGREGAR ---

			long nuevoTelefono;
			int nuevaRenta;
			final String SQL = "UPDATE propiedad SET Arrendatario = ?, Telefono = ?, Direccion = ?, Renta = ? " +
						 "WHERE idPropiedad = ? AND idUsuario_fk = ?";

			try (Connection con = conector.conectar();
				 PreparedStatement ps = con != null ? con.prepareStatement(SQL) : null)
			{
				nuevoTelefono = Long.parseLong(nuevoTelefonoStr);
				nuevaRenta = Integer.parseInt(nuevaRentaStr);
				
                // Validación de Renta (rango)
                if (nuevaRenta > 99999) {
                    JOptionPane.showMessageDialog(contentPane, "Error: La 'Renta' no puede ser mayor a 99,999.", "Valor Fuera de Rango", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
				if (con == null) {
					JOptionPane.showMessageDialog(contentPane, "Error de conexión.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				ps.setString(1, nuevoArrendatario);
				ps.setLong(2, nuevoTelefono);
				ps.setString(3, nuevaDireccion);
				ps.setInt(4, nuevaRenta);
				ps.setInt(5, idPropiedad); 
				ps.setInt(6, idUsuarioActivo); 

				if (ps.executeUpdate() > 0) {
					JOptionPane.showMessageDialog(contentPane, "Propiedad actualizada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					cargarPropiedades();
				} else {
					JOptionPane.showMessageDialog(contentPane, "No se pudo actualizar la propiedad.", "Error", JOptionPane.ERROR_MESSAGE);
				}

			} catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(contentPane, "Error en el formato del teléfono o la renta.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                // Manejo de duplicados (código 1062)
                if (ex.getErrorCode() == 1062) {
                    JOptionPane.showMessageDialog(contentPane, "Error: El número de teléfono ya está registrado.", "Dato Duplicado", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(contentPane, "Error de base de datos: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
                }
				ex.printStackTrace();
			}
		}
	}
	
	// Carga los datos de las propiedades del usuario activo en la tabla.
	private void cargarPropiedades() {
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Arrendatario");
		model.addColumn("Teléfono");
		model.addColumn("Dirección");
		model.addColumn("Renta");

		int contador = 0;
		final String SQL = "SELECT idPropiedad, Arrendatario, Telefono, Direccion, Renta FROM propiedad WHERE idUsuario_fk = ?";

		try (Connection con = conector.conectar();
			 PreparedStatement ps = con != null ? con.prepareStatement(SQL) : null)
		{
			if (con == null) {
				JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos.");
				return;
			}
			
			ps.setInt(1, idUsuarioActivo);
			
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Object[] fila = new Object[5];
					fila[0] = rs.getInt("idPropiedad");
					fila[1] = rs.getString("Arrendatario");
					fila[2] = rs.getLong("Telefono");
					fila[3] = rs.getString("Direccion");
					fila[4] = rs.getInt("Renta");
					
					model.addRow(fila);
					contador++;
				}
			}

			tablaPropiedades.setModel(model);
			
			// Formatear Renta con $
			tablaPropiedades.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
				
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
			
			ajustarAnchosColumnas(tablaPropiedades);
			
			// Ocultar Columna ID
			TableColumn idColumn = tablaPropiedades.getColumnModel().getColumn(0);
			idColumn.setMinWidth(0);
			idColumn.setMaxWidth(0);
			idColumn.setPreferredWidth(0);
			idColumn.setResizable(false);
			
			lblContador.setText("Propiedades: " + contador);

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar los datos: " + e.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}
	}
	
	// Ajusta el ancho de las columnas visibles de la tabla.
	private void ajustarAnchosColumnas(JTable table) {
		for (int column = 1; column < table.getColumnCount(); column++) {
			TableColumn tableColumn = table.getColumnModel().getColumn(column);
			int preferredWidth = 0;

			TableCellRenderer headerRenderer = tableColumn.getHeaderRenderer();
			headerRenderer = Objects.requireNonNullElseGet(headerRenderer, table.getTableHeader()::getDefaultRenderer);
			
			Component headerComp = headerRenderer.getTableCellRendererComponent(
					table, tableColumn.getHeaderValue(), false, false, 0, column);
			preferredWidth = headerComp.getPreferredSize().width;

			for (int row = 0; row < table.getRowCount(); row++) {
				TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
				Component c = table.prepareRenderer(cellRenderer, row, column);
				preferredWidth = Math.max(preferredWidth, c.getPreferredSize().width);
			}
			
			tableColumn.setPreferredWidth(preferredWidth + 15);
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