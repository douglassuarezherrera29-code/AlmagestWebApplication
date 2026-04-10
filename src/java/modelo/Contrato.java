/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.sql.Date;

public class Contrato {
    private int id;
    private int idCliente;
    private String descripcion;
    private Date fechaInicio;
    private Date fechaFin;
    private double costo;

    public Contrato() {}

    public Contrato(int idCliente, String descripcion, Date fechaInicio, Date fechaFin, double costo) {
        this.idCliente = idCliente;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costo = costo;
    }

    public int getId() { return id; }
    public int getIdCliente() { return idCliente; }
    public String getDescripcion() { return descripcion; }
    public Date getFechaInicio() { return fechaInicio; }
    public Date getFechaFin() { return fechaFin; }
    public double getCosto() { return costo; }

    public void setId(int id) { this.id = id; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
    public void setCosto(double costo) { this.costo = costo; }
}
}
