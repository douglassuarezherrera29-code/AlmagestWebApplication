<%-- 
    Document   : alquiler
    Created on : 7/04/2026, 10:43:01 PM
    Author     : dougl
--%>

<%@ page import="java.util.List" %>
<%@ page import="modelo.Cliente" %>
<%@ page import="modelo.Herramienta" %>
<%@ page import="dao.ClienteDAO" %>
<%@ page import="dao.HerramientaDAO" %>

<h2>Registrar Alquiler</h2>

<form action="AlquilerServlet" method="post">

    Cliente:
    <select name="cliente">
        <%
            ClienteDAO cdao = new ClienteDAO();
            for (Cliente c : cdao.listar()) {
        %>
        <option value="<%= c.getId() %>"><%= c.getNombre() %></option>
        <% } %>
    </select><br><br>

    Herramienta:
    <select name="herramienta">
        <%
            HerramientaDAO hdao = new HerramientaDAO();
            for (Herramienta h : hdao.listar()) {
        %>
        <option value="<%= h.getId() %>"><%= h.getNombre() %></option>
        <% } %>
    </select><br><br>

    Fecha inicio: <input type="date" name="inicio" required><br><br>
    Fecha fin: <input type="date" name="fin" required><br><br>

    Precio por día: <input type="number" step="0.01" name="precio" required><br><br>

    <button type="submit">Registrar alquiler</button>
</form>

<br>
<a href="menu.jsp">Volver al menú</a>
