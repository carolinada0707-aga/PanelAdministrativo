/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import AccesoDatos.ProductoDAO;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Producto;

/**
 *
 * @author user
 */
public class VentProductos extends JDialog {
    private JTextField txtId = new JTextField(5), txtNombre = new JTextField(10), 
                       txtPrecio = new JTextField(5), txtStock = new JTextField(5);
    private JTable tabla = new JTable();
    private DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio", "Stock"}, 0);
    private ProductoDAO dao = new ProductoDAO();

    public VentProductos(Frame parent) {
        super(parent, "Gestión de Productos", true);
        setLayout(new BorderLayout());
        tabla.setModel(modelo);
        
        JPanel panelInputs = new JPanel(new GridLayout(2, 4, 5, 5));
        panelInputs.add(new JLabel("ID:")); panelInputs.add(txtId);
        panelInputs.add(new JLabel("Nombre:")); panelInputs.add(txtNombre);
        panelInputs.add(new JLabel("Precio:")); panelInputs.add(txtPrecio);
        panelInputs.add(new JLabel("Stock:")); panelInputs.add(txtStock);

        JPanel panelBotones = new JPanel();
        JButton btnCrear = new JButton("Guardar"), btnModificar = new JButton("Editar"), btnEliminar = new JButton("Eliminar");
        panelBotones.add(btnCrear); panelBotones.add(btnModificar); panelBotones.add(btnEliminar);

        add(panelInputs, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnCrear.addActionListener(e -> {
            dao.crear(new Producto(Integer.parseInt(txtId.getText()), txtNombre.getText(), Double.parseDouble(txtPrecio.getText()), Integer.parseInt(txtStock.getText())));
            cargarDatos();
        });
        btnModificar.addActionListener(e -> {
            dao.actualizar(new Producto(Integer.parseInt(txtId.getText()), txtNombre.getText(), Double.parseDouble(txtPrecio.getText()), Integer.parseInt(txtStock.getText())));
            cargarDatos();
        });
        btnEliminar.addActionListener(e -> {
            dao.eliminar(Integer.parseInt(txtId.getText()));
            cargarDatos();
        });
        pack();
        setLocationRelativeTo(parent);
        cargarDatos();
    }
    private void cargarDatos() {
        modelo.setRowCount(0);
        for (Producto p : dao.listar()) {
            modelo.addRow(new Object[]{p.getId_prod(), p.getNombre_prod(), p.getPrecio_unitario(), p.getStock()});
        }
    }
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Instancia la ventana (pasa un Frame vacío y true para el modal)
                VentProductos dialog = new VentProductos(new javax.swing.JFrame());
                
                // Centra la ventana en pantalla
                dialog.setLocationRelativeTo(null);
                
                // Cierra la aplicación al cerrar esta ventana
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                
                // Muestra la ventana
                dialog.setVisible(true);
            }
        });
    }
}
