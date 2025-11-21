package repositorio;

import java.sql.SQLException;
import java.util.List;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public interface Repository<T> {
    List<T> listar() throws SQLException;
    T porId(Long id) throws SQLException;
    void guardar(T t) throws SQLException;
    void eliminar(Long id) throws SQLException;
}