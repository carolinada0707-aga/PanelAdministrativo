/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccesoDatos;

import java.sql.*;
import java.sql.Connection;
import conexion.Conexion;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import modelo.Factura;

/**
 *
 * @author Carolina y Thaliana
 */
public class FacturaDAO {
    
    public boolean insertar(Factura factura) {
        String sql = "INSERT INTO facturas (numero_fact, cliente, fecha_fact, total_fact) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, factura.getNumero_fact());
            pstmt.setString(2, factura.getCliente());
            pstmt.setString(3, factura.getFecha_fact());
            pstmt.setDouble(4, factura.getTotal_fact());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar factura: " + e.getMessage());
            return false;
        }
    }

    //listar facturas
    public List<Factura> listar() {
        List<Factura> lista = new ArrayList<>();
        String sql = "SELECT * FROM facturas";
        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Factura f = new Factura(
                    rs.getInt("id_fact"),
                    rs.getString("numero_fact"),
                    rs.getString("cliente"),
                    rs.getString("fecha_fact"),
                    rs.getDouble("total_fact")
                );
                lista.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar facturas: " + e.getMessage());
        }
        return lista;
    }
    public boolean guardarFactura(Factura factura) {
        String sql = "INSERT INTO FACTURAS (numero_fact, cliente, fecha_fact, total_fact) VALUES (?, ?, ?, ?)";
        
        try (Connection cn = Conexion.getConexion();
             PreparedStatement pst = cn.prepareStatement(sql)) {
            
            pst.setString(1, factura.getNumero_fact());
            pst.setString(2, factura.getCliente());
            pst.setString(3, factura.getFecha_fact());
            pst.setDouble(4, factura.getTotal_fact());
            
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al guardar factura: " + e.getMessage());
            return false;
        }
    }

   
    public boolean guardarDetalles(String numFactura, DefaultTableModel modeloTabla) {
    String sqlInsert = "INSERT INTO DETALLE_FACTURA (numero_fact, producto, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
    String sqlUpdateStock = "UPDATE PRODUCTOS SET stock = stock - ? WHERE nombre_prod = ?";

    try (Connection cn = Conexion.getConexion();
         PreparedStatement pstInsert = cn.prepareStatement(sqlInsert);
         PreparedStatement pstStock = cn.prepareStatement(sqlUpdateStock)) {

        cn.setAutoCommit(false);

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String producto = String.valueOf(modeloTabla.getValueAt(i, 0)).trim();
            int cantidad = Integer.parseInt(String.valueOf(modeloTabla.getValueAt(i, 1)).trim());
            double precioUnitario = Double.parseDouble(
                String.valueOf(modeloTabla.getValueAt(i, 2)).replace("$", "").replace(",", "").trim()
            );
            double subtotal = Double.parseDouble(
                String.valueOf(modeloTabla.getValueAt(i, 3)).replace("$", "").replace(",", "").trim()
            );

            pstInsert.setString(1, numFactura);
            pstInsert.setString(2, producto);
            pstInsert.setInt(3, cantidad);
            pstInsert.setDouble(4, precioUnitario);
            pstInsert.setDouble(5, subtotal);
            pstInsert.addBatch();

            pstStock.setInt(1, cantidad);
            pstStock.setString(2, producto);
            pstStock.addBatch();
        }

        pstInsert.executeBatch();
        pstStock.executeBatch();

        cn.commit();
        return true;

    } catch (SQLException | NumberFormatException e) {
        System.out.println("Error al guardar detalles y actualizar stock: " + e.getMessage());
        return false;
    }
}
   
}

