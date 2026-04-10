<%-- 
    Document   : Login
    Created on : 2/12/2025, 09:38:58 PM
    Author     : dougl
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - ALMAGEST</title>
</head>
<body>
    <h2>Ingreso al sistema</h2>

    <form action="LoginServlet" method="post">
        Usuario: <input type="text" name="usuario" required><br><br>
        Contraseña: <input type="password" name="password" required><br><br>
        <button type="submit">Ingresar</button>
    </form>

    <p style="color:red">${mensaje}</p>
</body>
</html>