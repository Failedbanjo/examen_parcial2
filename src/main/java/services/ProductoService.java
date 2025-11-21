package services;

import models.Categoria;
import models.Producto;
import java.util.List;
import java.util.Optional;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Long id);
    void guardar(Producto producto);
    void eliminar(Long id);

    List<Categoria> listarCategoria();
    Optional<Categoria> porIdCategoria(Long id);
}