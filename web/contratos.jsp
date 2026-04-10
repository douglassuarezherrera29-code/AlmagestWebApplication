<%-- 
    Document   : contratos
    Created on : 7/04/2026, 10:46:19 PM
    Author     : dougl
--%>



<%@ page import="java.util.List" %>
<%@ page import="modelo.Contrato" %>
<%@ page import="modelo.Cliente" %>
<%@ page import="dao.ClienteDAO" %>

<h2>Gestión de Contratos</h2>

<form action="ContratoServlet" method="post">

    Cliente:
    <select name="cliente">
        <%
            ClienteDAO cdao = new ClienteDAO();
            for (Cliente c : cdao.listar()) {
        %>
        <option value="<%= c.getId() %>"><%= c.getNombre() %></option>
        <% } %>
    </select><br><br>

    Descripción:<br>
    <textarea name="descripcion" required></textarea><br><br>

    Fecha inicio: <input type="date" name="inicio" required><br><br>
    Fecha fin: <input type="date" name="fin"><br><br>

    Costo: <input type="number" step="0.01" name="costo"><br><br>

    <button type="submit">Guardar contrato</button>
</form>

<hr>

<table border="1">
<tr>
    <th>ID</th><th>Cliente</th><th>Descripción</th><th>Inicio</th><th>Fin</th><th>Costo</th><th>Acciones</th>
</tr>
<%
    List<Contrato> lista = (List<Contrato>) request.getAttribute("lista");
    if (lista != null) {
        for (Contrato c : lista) {
%>
<tr>
    <td><%= c.getId() %></td>
    <td><%= c.getIdCliente() %></td>
    <td><%= c.getDescripcion() %></td>
    <td><%= c.getFechaInicio() %></td>
    <td><%= c.getFechaFin() %></td>
    <td><%= c.getCosto() %></td>
    <td>
        <a href="ContratoServlet?accion=eliminar&id=<%= c.getId() %>">Eliminar</a>
    </td>
</tr>
<%
        }
    }
%>
</table>

<br>
<a href="menu.jsp">Volver al menú</a>