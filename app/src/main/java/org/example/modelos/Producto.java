package org.example.modelos;

import java.math.BigDecimal;

public class Producto {
    private int productoId;
    private String productoNombre;
    private BigDecimal productoPrecio;
    private int productoExistencia;
    private int categoriaId;

    public Producto() {
    }

    public Producto(int productoId, String productoNombre, BigDecimal productoPrecio,
                     int productoExistencia, int categoriaId) {
        this.productoId = productoId;
        this.productoNombre = productoNombre;
        this.productoPrecio = productoPrecio;
        this.productoExistencia = productoExistencia;
        this.categoriaId = categoriaId;
    }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public String getProductoNombre() { return productoNombre; }
    public void setProductoNombre(String productoNombre) { this.productoNombre = productoNombre; }

    public BigDecimal getProductoPrecio() { return productoPrecio; }
    public void setProductoPrecio(BigDecimal productoPrecio) { this.productoPrecio = productoPrecio; }

    public int getProductoExistencia() { return productoExistencia; }
    public void setProductoExistencia(int productoExistencia) { this.productoExistencia = productoExistencia; }

    public int getCategoriaId() { return categoriaId; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }

    @Override
    public String toString() {
        return "Producto{id=" + productoId + ", nombre='" + productoNombre + "', precio=" + productoPrecio
                + ", existencia=" + productoExistencia + ", categoriaId=" + categoriaId + "}";
    }
}
