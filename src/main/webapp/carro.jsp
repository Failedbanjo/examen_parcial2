<%--
  autor: Jair Patiño
  fecha: 21/11/2025
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.DetalleCarro" %>
<%@ page import="models.ItemCarro" %>
<%
    DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
    double subtotal = 0, iva = 0, totalFinal = 0;
    if (detalleCarro != null) {
        subtotal = detalleCarro.getTotal();
        iva = subtotal * 0.15;
        totalFinal = subtotal + iva;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Carro de Compras</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles.css">
</head>
<body>
<h1>Carro de Compras</h1>
<% if (detalleCarro == null || detalleCarro.getItem().isEmpty()) { %>
<p>Lo sentimos no hay productos en el carro de compras !</p>
<% } else { %>
<div class="tabla-container">
    <table>
        <tr><th>id Producto</th><th>nombre</th><th>precio</th><th>cantidad</th><th>importe</th></tr>
        <% for (ItemCarro item : detalleCarro.getItem()) { %>
        <tr>
            <td><%= item.getProducto().getId() %></td>
            <td><%= item.getProducto().getNombreProducto() %></td>
            <td><%= String.format("%.2f", item.getProducto().getPrecio()) %></td>
            <td><%= item.getCantidad() %></td>
            <td><%= String.format("%.2f", item.getSubtotal()) %></td>
        </tr>
        <% } %>
        <tr><td colspan="4" style="text-align: right">Subtotal: </td><td><%= String.format("%.2f", subtotal) %></td></tr>
        <tr><td colspan="4" style="text-align: right">IVA (15%): </td><td><%= String.format("%.2f", iva) %></td></tr>
        <tr><td colspan="4" style="text-align: right; font-weight: bold;">Total: </td><td style="font-weight: bold;"><%= String.format("%.2f", totalFinal) %></td></tr>
    </table>
</div>
<% } %>
<div class="links">
    <p><a href="<%=request.getContextPath()%>/productos">SEGUIR COMPRANDO</a></p>
    <p><a href="<%=request.getContextPath()%>/index.html">Volver</a></p>
    <% if (detalleCarro != null && !detalleCarro.getItem().isEmpty()) { %>
    <p><a href="<%=request.getContextPath()%>/generar-factura">Descargar Factura (PDF)</a></p>
    <% } %>
</div>
</body>
</html>