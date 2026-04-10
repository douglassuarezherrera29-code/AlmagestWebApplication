/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import dao.MantenimientoDAO;
import modelo.Mantenimiento;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/MantenimientoServlet")
public class MantenimientoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        MantenimientoDAO dao = new MantenimientoDAO();

        if ("listar".equals(accion)) {
            List<Mantenimiento> lista = dao.listar();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("mantenimientos.jsp").forward(request, response);

        } else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("MantenimientoServlet?accion=listar");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idHerramienta = Integer.parseInt(request.getParameter("herramienta"));
        Date fecha = Date.valueOf(request.getParameter("fecha"));
        String descripcion = request.getParameter("descripcion");
        double costo = Double.parseDouble(request.getParameter("costo"));

        Mantenimiento m = new Mantenimiento(idHerramienta, fecha, descripcion, costo);
        new MantenimientoDAO().insertar(m);

        response.sendRedirect("MantenimientoServlet?accion=listar");
    }
}