<%-- 
    Document   : herramientas
    Created on : 7/04/2026, 10:39:24 PM
    Author     : dougl
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Herramienta" %>

<h2>Gestión de Herramientas</h2>

<form action="HerramientaServlet" method="post">
    Nombre: <input type="text" name="nombre" required>
    Descripción: <input type="text" name="descripcion">
    Estado:
    <select name="estado">
        <option value="disponible">Disponible</option>
        <option value="alquilada">Alquilada</option>
        <option value="mantenimiento">Mantenimiento</option>
    </select>
    Precio alquiler: <input type="number" step="0.01" name="precio" required>
    <button type="submit">Guardar</button>
</form>

<hr>

<table border="1">
<tr>
    <th>ID</th><th>Nombre</th><th>Descripción</th><th>Estado</th><th>Precio</th><th>Acciones</th>
</tr>
<%
    List<Herramienta> lista = (List<Herramienta>) request.getAttribute("lista");
    if (lista != null) {
        for (Herramienta h : lista) {
%>
<tr>
    <td><%= h.getId() %></td>
    <td><%= h.getNombre() %></td>
    <td><%= h.getDescripcion() %></td>
    <td><%= h.getEstado() %></td>
    <td><%= h.getPrecioAlquiler() %></td>
    <td>
        <a href="HerramientaServlet?accion=eliminar&id=<%= h.getId() %>">Eliminar</a>
    </td>
</tr>
<%
        }
    }
%>
</table>

<br>
<a href="menu.jsp">Volver al menú</a>
