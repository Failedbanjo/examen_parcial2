<%--
  autor: Jair Patiño
  fecha: 21/11/2025
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*, models.Producto, java.util.Optional" %>
<%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    Optional<String> username = (Optional<String>) request.getAttribute("username");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Productos</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles.css">
</head>
<body>
<h1>Listado de Productos</h1>

<% if (username.isPresent()) { %>
<div class="bienvenido">Hola <span class="admin"><%= username.get() %></span> Bienvenido!</div>
<div class="links">
    <p><a href="<%= request.getContextPath() %>/productos/form">Crear un producto</a></p>
</div>
<% } %>

<div class="tabla-container">
    <table>
        <tr>
            <th>ID</th><th>Código</th><th>Nombre</th><th>Categoría</th><th>Stock</th><th>F. Elab</th><th>F. Cad</th>
            <% if (username.isPresent()) { %> <th>Precio</th><th>Acción</th> <% } %>
        </tr>
        <% for (Producto p : productos) { %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getCodigo() %></td>
            <td><%= p.getNombreProducto() %></td>
            <td><%= (p.getCategoria() != null) ? p.getCategoria().getNombreCategoria() : "N/A" %></td>
            <td><%= p.getStock() %></td>
            <td><%= p.getFechaElaboracion() %></td>
            <td><%= p.getFechaCaducidad() %></td>
            <% if (username.isPresent()) { %>
            <td><%= p.getPrecio() %></td>
            <td>
                <a href="<%= request.getContextPath() %>/agregar-carro?id=<%= p.getId() %>">Agregar</a> |
                <a href="<%= request.getContextPath() %>/productos/form?id=<%= p.getId() %>">Editar</a>
            </td>
            <% } %>
        </tr>
        <% } %>
    </table>
</div>

<div class="links">
    <p><a href="<%=request.getContextPath()%>/index.html">Volver al Inicio</a></p>
    <% if (username.isPresent()) { %>
    <p><a href="<%=request.getContextPath()%>/ver-carro">Ver Carrito</a></p>
    <p><a href="<%=request.getContextPath()%>/logout">Cerrar Sesión</a></p>
    <% } else { %>
    <p><a href="<%=request.getContextPath()%>/login.html">Iniciar Sesión</a></p>
    <% } %>
</div>
</body>
</html>