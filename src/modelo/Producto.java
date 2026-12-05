/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Carolina y Thaliana
 */
public class Producto {
    private int id_prod;
    private String nombre_prod;
    private double precio_unitario;
    private int stock;

    public Producto() {
    }

    public Producto(int id_prod, String nombre_prod, double precio_unitario, int stock) {
        this.id_prod = id_prod;
        this.nombre_prod = nombre_prod;
        this.precio_unitario = precio_unitario;
        this.stock = stock;
    }

    public int getId_prod() {
        return id_prod;
    }
    public void setId_prod(int id_prod) {
        this.id_prod = id_prod;
    }

    public String getNombre_prod() {
        return nombre_prod;
    }
    public void setNombre_prod(String nombre_prod) {
        this.nombre_prod = nombre_prod;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }
    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
}
