/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

public class Herramienta {
    private int id;
    private String nombre;
    private String descripcion;
    private String estado;
    private double precioAlquiler;

    public Herramienta() {}

    public Herramienta(String nombre, String descripcion, String estado, double precioAlquiler) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.precioAlquiler = precioAlquiler;
    }

    public Herramienta(int id, String nombre, String descripcion, String estado, double precioAlquiler) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.precioAlquiler = precioAlquiler;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getEstado() { return estado; }
    public double getPrecioAlquiler() { return precioAlquiler; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setPrecioAlquiler(double precioAlquiler) { this.precioAlquiler = precioAlquiler; }
}