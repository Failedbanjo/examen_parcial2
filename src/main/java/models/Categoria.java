package models;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public class Categoria {
    private Long id;
    private String nombreCategoria;
    private String descripcion;
    private int condicion;

    public Categoria() {}

    public Categoria(Long id, int condicion, String descripcion, String nombreCategoria) {
        this.id = id;
        this.condicion = condicion;
        this.descripcion = descripcion;
        this.nombreCategoria = nombreCategoria;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getCondicion() { return condicion; }
    public void setCondicion(int condicion) { this.condicion = condicion; }
}