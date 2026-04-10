/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import modelo.Contrato;
import util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO {

    public void insertar(Contrato c) {
        String sql = "INSERT INTO contratos(id_cliente, descripcion, fecha_inicio, fecha_fin, costo) VALUES(?,?,?,?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, c.getIdCliente());
            ps.setString(2, c.getDescripcion());
            ps.setDate(3, c.getFechaInicio());
            ps.setDate(4, c.getFechaFin());
            ps.setDouble(5, c.getCosto());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error insertar contrato: " + e.getMessage());
        }
    }

    public List<Contrato> listar() {
        List<Contrato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contratos";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Contrato c = new Contrato();
                c.setId(rs.getInt("id"));
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setDescripcion(rs.getString("descripcion"));
                c.setFechaInicio(rs.getDate("fecha_inicio"));
                c.setFechaFin(rs.getDate("fecha_fin"));
                c.setCosto(rs.getDouble("costo"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Error listar contratos: " + e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM contratos WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error eliminar contrato: " + e.getMessage());
        }
    }
}