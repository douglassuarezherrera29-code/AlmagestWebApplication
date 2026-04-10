/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import dao.ClienteDAO;
import modelo.Cliente;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/ClienteServlet")
public class ClienteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        ClienteDAO dao = new ClienteDAO();

        if ("listar".equals(accion)) {
            List<Cliente> lista = dao.listar();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("clientes.jsp").forward(request, response);

        } else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("ClienteServlet?accion=listar");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");

        Cliente c = new Cliente(nombre, correo, telefono);
        new ClienteDAO().insertar(c);

        response.sendRedirect("ClienteServlet?accion=listar");
    }
}
