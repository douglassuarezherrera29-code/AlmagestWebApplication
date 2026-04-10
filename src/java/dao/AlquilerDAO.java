/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import modelo.Alquiler;
import util.Conexion;
import java.sql.*;

public class AlquilerDAO {

    public void insertar(Alquiler a) {
        String sql = "INSERT INTO alquiler(id_cliente, id_herramienta, fecha_inicio, fecha_fin, costo_total) VALUES(?,?,?,?,?)";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, a.getIdCliente());
            ps.setInt(2, a.getIdHerramienta());
            ps.setDate(3, a.getFechaInicio());
            ps.setDate(4, a.getFechaFin());
            ps.setDouble(5, a.getCostoTotal());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error insertar alquiler: " + e.getMessage());
        }
    }
}