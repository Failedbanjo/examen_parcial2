package models;

import java.time.LocalDate;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public class Producto {
    private Long id;
    private String nombreProducto;
    private Categoria categoria;
    private double precio;
    private int stock;
    private String descripcion;
    private String codigo;
    private LocalDate fechaElaboracion;
    private LocalDate fechaCaducidad;
    private int condicion;

    public Producto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public LocalDate getFechaElaboracion() { return fechaElaboracion; }
    public void setFechaElaboracion(LocalDate fechaElaboracion) { this.fechaElaboracion = fechaElaboracion; }
    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(LocalDate fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }
    public int getCondicion() { return condicion; }
    public void setCondicion(int condicion) { this.condicion = condicion; }

    public String getTipo() { return (categoria != null) ? categoria.getNombreCategoria() : ""; }
}