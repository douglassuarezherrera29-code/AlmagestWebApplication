<%-- 
    Document   : mantenimientos
    Created on : 7/04/2026, 10:55:54 PM
    Author     : dougl
--%>

<%@ page import="java.util.List" %>
<%@ page import="modelo.Mantenimiento" %>
<%@ page import="modelo.Herramienta" %>
<%@ page import="dao.HerramientaDAO" %>

<h2>Gestión de Mantenimientos</h2>

<form action="MantenimientoServlet" method="post">

    Herramienta:
    <select name="herramienta">
        <%
            HerramientaDAO hdao = new HerramientaDAO();
            for (Herramienta h : hdao.listar()) {
        %>
        <option value="<%= h.getId() %>"><%= h.getNombre() %></option>
        <% } %>
    </select><br><br>

    Fecha: <input type="date" name="fecha" required><br><br>

    Descripción:<br>
    <textarea name="descripcion" required></textarea><br><br>

    Costo: <input type="number" step="0.01" name="costo"><br><br>

    <button type="submit">Registrar mantenimiento</button>
</form>

<hr>

<table border="1">
<tr>
    <th>ID</th><th>Herramienta</th><th>Fecha</th><th>Descripción</th><th>Costo</th><th>Acciones</th>
</tr>
<%
    List<Mantenimiento> lista = (List<Mantenimiento>) request.getAttribute("lista");
    if (lista != null) {
        for (Mantenimiento m : lista) {
%>
<tr>
    <td><%= m.getId() %></td>
    <td><%= m.getIdHerramienta() %></td>
    <td><%= m.getFecha() %></td>
    <td><%= m.getDescripcion() %></td>
    <td><%= m.getCosto() %></td>
    <td>
        <a href="MantenimientoServlet?accion=eliminar&id=<%= m.getId() %>">Eliminar</a>
    </td>
</tr>
<%
        }
    }
%>
</table>

<br>
<a href="menu.jsp">Volver al menú</a>
