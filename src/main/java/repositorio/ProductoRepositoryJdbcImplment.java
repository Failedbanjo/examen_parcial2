package repositorio;

import models.Categoria;
import models.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public class ProductoRepositoryJdbcImplment implements Repository<Producto> {
    private Connection conn;

    public ProductoRepositoryJdbcImplment(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT p.*, c.nombreCategoria as cat_nombre FROM producto p INNER JOIN categoria c ON p.idCategoria = c.id";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                productos.add(getProducto(rs));
            }
        }
        return productos;
    }

    @Override
    public Producto porId(Long id) throws SQLException {
        Producto producto = null;
        String sql = "SELECT p.*, c.nombreCategoria as cat_nombre FROM producto p INNER JOIN categoria c ON p.idCategoria = c.id WHERE p.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = getProducto(rs);
                }
            }
        }
        return producto;
    }

    @Override
    public void guardar(Producto producto) throws SQLException {
        String sql;
        if (producto.getId() != null && producto.getId() > 0) {
            sql = "UPDATE producto SET nombreProducto=?, stock=?, precio=?, descripcion=?, codigo=?, idCategoria=?, fecha_elaboracion=?, fecha_caducidad=?, condicion=? WHERE id=?";
        } else {
            sql = "INSERT INTO producto (nombreProducto, stock, precio, descripcion, codigo, idCategoria, fecha_elaboracion, fecha_caducidad, condicion) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, producto.getNombreProducto());
            stmt.setInt(2, producto.getStock());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setString(4, producto.getDescripcion());
            stmt.setString(5, producto.getCodigo());
            stmt.setLong(6, producto.getCategoria().getId());
            stmt.setDate(7, java.sql.Date.valueOf(producto.getFechaElaboracion()));
            stmt.setDate(8, java.sql.Date.valueOf(producto.getFechaCaducidad()));
            stmt.setInt(9, producto.getCondicion());

            if (producto.getId() != null && producto.getId() > 0) {
                stmt.setLong(10, producto.getId());
            }
            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM producto WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getLong("id"));
        p.setNombreProducto(rs.getString("nombreProducto"));
        p.setStock(rs.getInt("stock"));
        p.setPrecio(rs.getDouble("precio"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setCodigo(rs.getString("codigo"));
        p.setFechaElaboracion(rs.getDate("fecha_elaboracion").toLocalDate());
        p.setFechaCaducidad(rs.getDate("fecha_caducidad").toLocalDate());
        p.setCondicion(rs.getInt("condicion"));
        Categoria c = new Categoria();
        c.setId(rs.getLong("idCategoria"));
        c.setNombreCategoria(rs.getString("cat_nombre"));
        p.setCategoria(c);
        return p;
    }
}