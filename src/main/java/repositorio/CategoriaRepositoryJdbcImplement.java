package repositorio;

import models.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public class CategoriaRepositoryJdbcImplement implements Repository<Categoria> {
    private Connection conn;

    public CategoriaRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM categoria")) {
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setId(rs.getLong("id"));
                c.setNombreCategoria(rs.getString("nombreCategoria"));

                // ⭐️ AQUÍ ESTABA EL ERROR: Se quitó la tilde de "descripción"
                c.setDescripcion(rs.getString("descripcion"));

                c.setCondicion(rs.getInt("condicion"));
                categorias.add(c);
            }
        }
        return categorias;
    }

    @Override
    public Categoria porId(Long id) throws SQLException {
        Categoria c = null;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM categoria WHERE id=?")) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    c = new Categoria();
                    c.setId(rs.getLong("id"));
                    c.setNombreCategoria(rs.getString("nombreCategoria"));

                    // ⭐️ AQUÍ TAMBIÉN: Se quitó la tilde
                    c.setDescripcion(rs.getString("descripcion"));

                    c.setCondicion(rs.getInt("condicion"));
                }
            }
        }
        return c;
    }

    @Override
    public void guardar(Categoria t) throws SQLException {}
    @Override
    public void eliminar(Long id) throws SQLException {}
}