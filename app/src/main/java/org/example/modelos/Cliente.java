package org.example.modelos;

public class Cliente {
    private int clienteId;
    private String clienteNombre;
    private String clienteTelefono;
    private String clienteCorreo;

    public Cliente() {
    }

    public Cliente(int clienteId, String clienteNombre, String clienteTelefono, String clienteCorreo) {
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.clienteTelefono = clienteTelefono;
        this.clienteCorreo = clienteCorreo;
    }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }

    public String getClienteTelefono() { return clienteTelefono; }
    public void setClienteTelefono(String clienteTelefono) { this.clienteTelefono = clienteTelefono; }

    public String getClienteCorreo() { return clienteCorreo; }
    public void setClienteCorreo(String clienteCorreo) { this.clienteCorreo = clienteCorreo; }

    @Override
    public String toString() {
        return "Cliente{id=" + clienteId + ", nombre='" + clienteNombre + "', telefono='" + clienteTelefono + "'}";
    }
}
