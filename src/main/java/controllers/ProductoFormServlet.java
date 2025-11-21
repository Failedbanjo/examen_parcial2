package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Categoria;
import models.Producto;
import services.ProductoService;
import services.ProductoServiceJdbcImpl;

import java.io.IOException;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
@WebServlet("/productos/form")
public class ProductoFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoService service = new ProductoServiceJdbcImpl(conn);

        Long id;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L;
        }

        Producto producto = new Producto();
        producto.setCategoria(new Categoria());

        if (id > 0) {
            Optional<Producto> o = service.porId(id);
            if (o.isPresent()) {
                producto = o.get();
            }
        }

        req.setAttribute("categorias", service.listarCategoria());
        req.setAttribute("producto", producto);

        getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoService service = new ProductoServiceJdbcImpl(conn);

        String nombre = req.getParameter("nombre");
        String codigo = req.getParameter("codigo");
        Double precio;
        try { precio = Double.valueOf(req.getParameter("precio")); } catch (NumberFormatException e) { precio = 0.0; }
        Integer stock;
        try { stock = Integer.valueOf(req.getParameter("stock")); } catch (NumberFormatException e) { stock = 0; }
        String descripcion = req.getParameter("descripcion");
        Long categoriaId;
        try { categoriaId = Long.valueOf(req.getParameter("categoria")); } catch (NumberFormatException e) { categoriaId = 0L; }

        String fechaElabStr = req.getParameter("fecha_elaboracion");
        String fechaCadStr = req.getParameter("fecha_caducidad");
        LocalDate fechaElab = null;
        LocalDate fechaCad = null;

        Map<String, String> errores = new HashMap<>();
        if (nombre == null || nombre.isBlank()) errores.put("nombre", "El nombre es requerido");
        if (codigo == null || codigo.isBlank()) errores.put("codigo", "El código es requerido");
        if (precio <= 0) errores.put("precio", "El precio debe ser mayor a 0");
        if (stock <= 0) errores.put("stock", "El stock debe ser mayor a 0");
        if (categoriaId == 0) errores.put("categoria", "Debe seleccionar una categoría");

        try {
            if (fechaElabStr != null && !fechaElabStr.isBlank())
                fechaElab = LocalDate.parse(fechaElabStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            else errores.put("fecha_elaboracion", "La fecha de elaboración es requerida");

            if (fechaCadStr != null && !fechaCadStr.isBlank())
                fechaCad = LocalDate.parse(fechaCadStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            else errores.put("fecha_caducidad", "La fecha de caducidad es requerida");
        } catch (DateTimeParseException e) {
            errores.put("fechas", "Formato de fecha inválido");
        }

        Producto producto = new Producto();
        Long id;
        try { id = Long.parseLong(req.getParameter("id")); } catch (NumberFormatException e) { id = null; }
        producto.setId(id);
        producto.setNombreProducto(nombre);
        producto.setCodigo(codigo);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setDescripcion(descripcion);
        producto.setFechaElaboracion(fechaElab);
        producto.setFechaCaducidad(fechaCad);
        producto.setCondicion(1);

        Categoria c = new Categoria();
        c.setId(categoriaId);
        producto.setCategoria(c);

        if (errores.isEmpty()) {
            service.guardar(producto);
            resp.sendRedirect(req.getContextPath() + "/productos");
        } else {
            req.setAttribute("errores", errores);
            req.setAttribute("categorias", service.listarCategoria());
            req.setAttribute("producto", producto);
            getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
        }
    }
}