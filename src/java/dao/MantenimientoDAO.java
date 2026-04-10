/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import modelo.Mantenimiento;
import util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MantenimientoDAO {

    public void insertar(Mantenimiento m) {
        String sql = "INSERT INTO mantenimientos(id_herramienta, fecha, descripcion, costo) VALUES(?,?,?,?)";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, m.getIdHerramienta());
            ps.setDate(2, m.getFecha());
            ps.setString(3, m.getDescripcion());
            ps.setDouble(4, m.getCosto());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error insertar mantenimiento: " + e.getMessage());
        }
    }

    public List<Mantenimiento> listar() {
        List<Mantenimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimientos";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Mantenimiento m = new Mantenimiento();
                m.setId(rs.getInt("id"));
                m.setIdHerramienta(rs.getInt("id_herramienta"));
                m.setFecha(rs.getDate("fecha"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setCosto(rs.getDouble("costo"));
                lista.add(m);
            }
        } catch (Exception e) {
            System.out.println("Error listar mantenimientos: " + e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM mantenimientos WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error eliminar mantenimiento: " + e.getMessage());
        }
    }
}
