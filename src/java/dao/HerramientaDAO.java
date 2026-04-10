/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import modelo.Herramienta;
import util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HerramientaDAO {

    public void insertar(Herramienta h) {
        String sql = "INSERT INTO herramientas(nombre, descripcion, estado, precio_alquiler) VALUES(?,?,?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, h.getNombre());
            ps.setString(2, h.getDescripcion());
            ps.setString(3, h.getEstado());
            ps.setDouble(4, h.getPrecioAlquiler());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error insertar herramienta: " + e.getMessage());
        }
    }

    public List<Herramienta> listar() {
        List<Herramienta> lista = new ArrayList<>();
        String sql = "SELECT * FROM herramientas";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Herramienta h = new Herramienta(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getString("estado"),
                    rs.getDouble("precio_alquiler")
                );
                lista.add(h);
            }
        } catch (Exception e) {
            System.out.println("Error listar herramientas: " + e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM herramientas WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error eliminar herramienta: " + e.getMessage());
        }
    }
}