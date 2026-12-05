/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccesoDatos;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;

/**
 *
 * @author Thaliana y Carolina
 */
public class ProductoDAO {
    public double obtenerPrecioPorNombre(String nombre_prod) {
        double precio = 0.0;
        String sql = "SELECT precio_unitario FROM PRODUCTOS WHERE nombre_prod = ?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nombre_prod);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                precio = rs.getDouble("precio_unitario");
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener precio del producto: " + e.getMessage());
        }
        return precio;
    }
    
    public String[] obtenerPorId(int id) {
        String sql = "SELECT nombre_prod, precio_unitario FROM PRODUCTOS WHERE id_prod = ?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String nombre = rs.getString("nombre_prod");
                String precio = String.valueOf(rs.getDouble("precio_unitario"));
                return new String[]{nombre, precio};
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar producto por ID: " + e.getMessage());
        }
        return null;
    }
    public boolean crear(Producto p) {
        String sql = "INSERT INTO PRODUCTOS (nombre_prod, precio_unitario, stock) VALUES (?, ?, ?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre_prod());
            ps.setDouble(2, p.getPrecio_unitario());
            ps.setInt(3, p.getStock());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            //e.printStackTrace();
            java.util.logging.Logger.getLogger(ProductoDAO.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            return false;
        }
    }
    // lectura
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM PRODUCTOS";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Producto(
                    rs.getInt("id_prod"),
                    rs.getString("nombre_prod"),
                    rs.getDouble("precio_unitario"),
                    rs.getInt("stock")
                ));
            }
        } catch (SQLException e) {
            //e.printStackTrace();
            java.util.logging.Logger.getLogger(ProductoDAO.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
        }
        return lista;
    }
    // actualizar
    public boolean actualizar(Producto p) {
        String sql = "UPDATE PRODUCTOS SET nombre_prod = ?, precio_unitario = ?, stock = ? WHERE id_prod = ?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre_prod());
            ps.setDouble(2, p.getPrecio_unitario());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getId_prod());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            //e.printStackTrace();
            java.util.logging.Logger.getLogger(ProductoDAO.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            return false;
        }
    }
    //eliminar
    public boolean eliminar(int id_prod) {
        String sql = "DELETE FROM PRODUCTOS WHERE id_prod = ?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id_prod);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            //e.printStackTrace();
            java.util.logging.Logger.getLogger(ProductoDAO.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            return false;
        }
    }
}

