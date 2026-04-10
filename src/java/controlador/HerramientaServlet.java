/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import dao.HerramientaDAO;
import modelo.Herramienta;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/HerramientaServlet")
public class HerramientaServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        HerramientaDAO dao = new HerramientaDAO();

        if ("listar".equals(accion)) {
            List<Herramienta> lista = dao.listar();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("herramientas.jsp").forward(request, response);

        } else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("HerramientaServlet?accion=listar");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String estado = request.getParameter("estado");
        double precio = Double.parseDouble(request.getParameter("precio"));

        Herramienta h = new Herramienta(nombre, descripcion, estado, precio);
        new HerramientaDAO().insertar(h);

        response.sendRedirect("HerramientaServlet?accion=listar");
    }
}
