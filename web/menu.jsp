<%-- 
    Document   : menu
    Created on : 7/04/2026, 10:30:21 PM
    Author     : dougl
--%>

<%@ page import="modelo.Usuario" %>
<%
    Usuario u = (Usuario) session.getAttribute("usuario");
    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Bienvenido, <%= u.getNombreUsuario() %></h2>
<p>Rol: <%= u.getRol() %></p>

<ul>
    <li><a href="clientes.jsp">Clientes</a></li>
    <li><a href="herramientas.jsp">Herramientas</a></li>
    <li><a href="alquiler.jsp">Alquiler</a></li>
</ul>