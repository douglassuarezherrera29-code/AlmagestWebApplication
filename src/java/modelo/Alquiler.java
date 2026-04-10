/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.sql.Date;

public class Alquiler {
    private int id;
    private int idCliente;
    private int idHerramienta;
    private Date fechaInicio;
    private Date fechaFin;
    private double costoTotal;

    public Alquiler() {}

    public Alquiler(int idCliente, int idHerramienta, Date fechaInicio, Date fechaFin, double costoTotal) {
        this.idCliente = idCliente;
        this.idHerramienta = idHerramienta;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costoTotal = costoTotal;
    }

    public int getId() { return id; }
    public int getIdCliente() { return idCliente; }
    public int getIdHerramienta() { return idHerramienta; }
    public Date getFechaInicio() { return fechaInicio; }
    public Date getFechaFin() { return fechaFin; }
    public double getCostoTotal() { return costoTotal; }

    public void setId(int id) { this.id = id; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public void setIdHerramienta(int idHerramienta) { this.idHerramienta = idHerramienta; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
    public void setCostoTotal(double costoTotal) { this.costoTotal = costoTotal; }
}