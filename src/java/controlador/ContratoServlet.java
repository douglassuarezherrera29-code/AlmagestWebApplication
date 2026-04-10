/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import dao.ContratoDAO;
import modelo.Contrato;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/ContratoServlet")
public class ContratoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        ContratoDAO dao = new ContratoDAO();

        if ("listar".equals(accion)) {
            List<Contrato> lista = dao.listar();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("contratos.jsp").forward(request, response);

        } else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("ContratoServlet?accion=listar");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idCliente = Integer.parseInt(request.getParameter("cliente"));
        String descripcion = request.getParameter("descripcion");
        Date inicio = Date.valueOf(request.getParameter("inicio"));
        Date fin = Date.valueOf(request.getParameter("fin"));
        double costo = Double.parseDouble(request.getParameter("costo"));

        Contrato c = new Contrato(idCliente, descripcion, inicio, fin, costo);
        new ContratoDAO().insertar(c);

        response.sendRedirect("ContratoServlet?accion=listar");
    }
}
