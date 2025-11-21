<%--
  autor: Jair Patiño
  fecha: 21/11/2025
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*, models.*" %>
<%
    Map<String, String> errores = (Map<String, String>) request.getAttribute("errores");
    Producto producto = (Producto) request.getAttribute("producto");
    List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
    String titulo = (producto.getId() != null && producto.getId() > 0) ? "Editar Producto" : "Crear Producto";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= titulo %></title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles.css">
</head>
<body>
<h1><%= titulo %></h1>

<div class="login-container" style="width: 600px;">
    <form action="<%= request.getContextPath() %>/productos/form" method="post">
        <input type="hidden" name="id" value="<%= (producto.getId() != null) ? producto.getId() : "" %>">

        <div>
            <label>Nombre</label>
            <input type="text" name="nombre" value="<%= (producto.getNombreProducto() != null) ? producto.getNombreProducto() : "" %>">
            <% if(errores != null && errores.containsKey("nombre")){ %> <div style="color:red;"><%= errores.get("nombre") %></div> <% } %>
        </div>
        <div>
            <label>Código</label>
            <input type="text" name="codigo" value="<%= (producto.getCodigo() != null) ? producto.getCodigo() : "" %>">
            <% if(errores != null && errores.containsKey("codigo")){ %> <div style="color:red;"><%= errores.get("codigo") %></div> <% } %>
        </div>
        <div>
            <label>Precio</label>
            <input type="number" step="0.01" name="precio" value="<%= producto.getPrecio() > 0 ? producto.getPrecio() : "" %>">
            <% if(errores != null && errores.containsKey("precio")){ %> <div style="color:red;"><%= errores.get("precio") %></div> <% } %>
        </div>
        <div>
            <label>Stock</label>
            <input type="number" name="stock" value="<%= producto.getStock() > 0 ? producto.getStock() : "" %>">
            <% if(errores != null && errores.containsKey("stock")){ %> <div style="color:red;"><%= errores.get("stock") %></div> <% } %>
        </div>
        <div>
            <label>Categoría</label>
            <select name="categoria">
                <option value="">-- Seleccionar --</option>
                <% for(Categoria c : categorias){ %>
                <option value="<%= c.getId() %>" <%= (producto.getCategoria() != null && c.getId().equals(producto.getCategoria().getId())) ? "selected" : "" %>>
                    <%= c.getNombreCategoria() %>
                </option>
                <% } %>
            </select>
            <% if(errores != null && errores.containsKey("categoria")){ %> <div style="color:red;"><%= errores.get("categoria") %></div> <% } %>
        </div>
        <div>
            <label>Fecha Elaboración</label>
            <input type="date" name="fecha_elaboracion" value="<%= (producto.getFechaElaboracion() != null) ? producto.getFechaElaboracion() : "" %>">
            <% if(errores != null && errores.containsKey("fecha_elaboracion")){ %> <div style="color:red;"><%= errores.get("fecha_elaboracion") %></div> <% } %>
        </div>
        <div>
            <label>Fecha Caducidad</label>
            <input type="date" name="fecha_caducidad" value="<%= (producto.getFechaCaducidad() != null) ? producto.getFechaCaducidad() : "" %>">
            <% if(errores != null && errores.containsKey("fecha_caducidad")){ %> <div style="color:red;"><%= errores.get("fecha_caducidad") %></div> <% } %>
        </div>
        <div>
            <label>Descripción</label>
            <textarea name="descripcion" rows="3" style="width:100%"><%= (producto.getDescripcion() != null) ? producto.getDescripcion() : "" %></textarea>
        </div>
        <br>
        <div><input type="submit" value="Guardar"></div>
    </form>
    <div class="links" style="margin-top: 20px;">
        <a href="<%= request.getContextPath() %>/productos">Volver al Listado</a>
    </div>
</div>
</body>
</html>