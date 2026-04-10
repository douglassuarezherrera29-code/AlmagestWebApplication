/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import dao.AlquilerDAO;
import dao.HerramientaDAO;
import modelo.Alquiler;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;

@WebServlet("/AlquilerServlet")
public class AlquilerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idCliente = Integer.parseInt(request.getParameter("cliente"));
        int idHerramienta = Integer.parseInt(request.getParameter("herramienta"));
        Date inicio = Date.valueOf(request.getParameter("inicio"));
        Date fin = Date.valueOf(request.getParameter("fin"));

        long dias = (fin.getTime() - inicio.getTime()) / (1000 * 60 * 60 * 24);
        double precioDia = Double.parseDouble(request.getParameter("precio"));
        double total = dias * precioDia;

        Alquiler a = new Alquiler(idCliente, idHerramienta, inicio, fin, total);
        new AlquilerDAO().insertar(a);

        response.sendRedirect("menu.jsp");
    }
}