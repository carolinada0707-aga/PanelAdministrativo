/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

/**
 *
 * @author Carolina y Thaliana
 */
public class PruebaConexion {
     public static void main(String[] args) {
        System.out.println("Intentando conectar a la base de datos...");
        
        // llamar método d conexión
        Conexion.getConexion();
    }
}
