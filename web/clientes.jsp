<%-- 
    Document   : clientes
    Created on : 7/04/2026, 10:34:30 PM
    Author     : dougl
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Cliente" %>

<h2>Gestión de Clientes</h2>

<form action="ClienteServlet" method="post">
    Nombre: <input type="text" name="nombre" required>
    Correo: <input type="email" name="correo">
    Teléfono: <input type="text" name="telefono">
    <button type="submit">Guardar</button>
</form>

<hr>

<table border="1">
    <tr>
        <th>ID</th><th>Nombre</th><th>Correo</th><th>Teléfono</th><th>Acciones</th>
    </tr>
<%
    List<Cliente> lista = (List<Cliente>) request.getAttribute("lista");
    if (lista != null) {
        for (Cliente c : lista) {
%>
    <tr>
        <td><%= c.getId() %></td>
        <td><%= c.getNombre() %></td>
        <td><%= c.getCorreo() %></td>
        <td><%= c.getTelefono() %></td>
        <td>
            <a href="ClienteServlet?accion=eliminar&id=<%= c.getId() %>">Eliminar</a>
        </td>
    </tr>
<%
        }
    }
%>
</table>

<br>
<a href="menu.jsp">Volver al menú</a>