/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.sql.Date;

public class Mantenimiento {
    private int id;
    private int idHerramienta;
    private Date fecha;
    private String descripcion;
    private double costo;

    public Mantenimiento() {}

    public Mantenimiento(int idHerramienta, Date fecha, String descripcion, double costo) {
        this.idHerramienta = idHerramienta;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.costo = costo;
    }

    public int getId() { return id; }
    public int getIdHerramienta() { return idHerramienta; }
    public Date getFecha() { return fecha; }
    public String getDescripcion() { return descripcion; }
    public double getCosto() { return costo; }

    public void setId(int id) { this.id = id; }
    public void setIdHerramienta(int idHerramienta) { this.idHerramienta = idHerramienta; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCosto(double costo) { this.costo = costo; }
}
