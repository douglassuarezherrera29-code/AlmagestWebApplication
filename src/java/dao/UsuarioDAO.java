/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import modelo.Usuario;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public Usuario login(String usuario, String password) {
        Usuario u = null;
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario=? AND contraseña=?";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombreUsuario(rs.getString("nombre_usuario"));
                u.setCorreo(rs.getString("correo"));
                u.setRol(rs.getString("rol"));
            }
        } catch (Exception e) {
            System.out.println("Error login: " + e.getMessage());
        }
        return u;
    }
}
