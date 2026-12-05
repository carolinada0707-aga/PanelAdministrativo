/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Carolina y Thaliana
 */
public class Factura {
    private int id_fact;
    private String numero_fact;
    private String cliente;
    private String fecha_fact;
    private double total_fact;

    public Factura() {
    }
    
    public Factura(int id_fact, String numero_fact, String cliente, String fecha_fact, double total_fact) {
        this.id_fact = id_fact;
        this.numero_fact = numero_fact;
        this.cliente = cliente;
        this.fecha_fact = fecha_fact;
        this.total_fact = total_fact;
    }

    public int getId_fact() {
        return id_fact;
    }
    public void setId_fact(int id_fact) {
        this.id_fact = id_fact;
    }

    public String getNumero_fact() {
        return numero_fact;
    }
    public void setNumero_fact(String numero_fact) {
        this.numero_fact = numero_fact;
    }

    public String getCliente() {
        return cliente;
    }
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getFecha_fact() {
        return fecha_fact;
    }
    public void setFecha_fact(String fecha_fact) {
        this.fecha_fact = fecha_fact;
    }

    public double getTotal_fact() {
        return total_fact;
    }
    public void setTotal_fact(double total_fact) {
        this.total_fact = total_fact;
    }
    
    
    
}
