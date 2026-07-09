package org.example.modelos;

import java.math.BigDecimal;
import java.sql.Date;

public class Venta {
    private int ventaId;
    private Date ventaFecha;
    private BigDecimal ventaTotal;
    private int usuarioId;
    private int clienteId;

    public Venta() {
    }

    public Venta(int ventaId, Date ventaFecha, BigDecimal ventaTotal, int usuarioId, int clienteId) {
        this.ventaId = ventaId;
        this.ventaFecha = ventaFecha;
        this.ventaTotal = ventaTotal;
        this.usuarioId = usuarioId;
        this.clienteId = clienteId;
    }

    public int getVentaId() { return ventaId; }
    public void setVentaId(int ventaId) { this.ventaId = ventaId; }

    public Date getVentaFecha() { return ventaFecha; }
    public void setVentaFecha(Date ventaFecha) { this.ventaFecha = ventaFecha; }

    public BigDecimal getVentaTotal() { return ventaTotal; }
    public void setVentaTotal(BigDecimal ventaTotal) { this.ventaTotal = ventaTotal; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    @Override
    public String toString() {
        return "Venta{id=" + ventaId + ", fecha=" + ventaFecha + ", total=" + ventaTotal
                + ", usuarioId=" + usuarioId + ", clienteId=" + clienteId + "}";
    }
}
