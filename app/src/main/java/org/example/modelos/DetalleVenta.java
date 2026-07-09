package org.example.modelos;

import java.math.BigDecimal;

public class DetalleVenta {
    private int detalleventaId;
    private int detalleventaCantidad;
    private BigDecimal detalleventaPrecio;
    private BigDecimal detalleventaSubtotal;
    private int productoId;
    private int ventaId;

    public DetalleVenta() {
    }

    public DetalleVenta(int detalleventaId, int detalleventaCantidad, BigDecimal detalleventaPrecio,
                         BigDecimal detalleventaSubtotal, int productoId, int ventaId) {
        this.detalleventaId = detalleventaId;
        this.detalleventaCantidad = detalleventaCantidad;
        this.detalleventaPrecio = detalleventaPrecio;
        this.detalleventaSubtotal = detalleventaSubtotal;
        this.productoId = productoId;
        this.ventaId = ventaId;
    }

    public int getDetalleventaId() { return detalleventaId; }
    public void setDetalleventaId(int detalleventaId) { this.detalleventaId = detalleventaId; }

    public int getDetalleventaCantidad() { return detalleventaCantidad; }
    public void setDetalleventaCantidad(int detalleventaCantidad) { this.detalleventaCantidad = detalleventaCantidad; }

    public BigDecimal getDetalleventaPrecio() { return detalleventaPrecio; }
    public void setDetalleventaPrecio(BigDecimal detalleventaPrecio) { this.detalleventaPrecio = detalleventaPrecio; }

    public BigDecimal getDetalleventaSubtotal() { return detalleventaSubtotal; }
    public void setDetalleventaSubtotal(BigDecimal detalleventaSubtotal) { this.detalleventaSubtotal = detalleventaSubtotal; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public int getVentaId() { return ventaId; }
    public void setVentaId(int ventaId) { this.ventaId = ventaId; }

    @Override
    public String toString() {
        return "DetalleVenta{id=" + detalleventaId + ", ventaId=" + ventaId + ", productoId=" + productoId
                + ", cantidad=" + detalleventaCantidad + ", subtotal=" + detalleventaSubtotal + "}";
    }
}
