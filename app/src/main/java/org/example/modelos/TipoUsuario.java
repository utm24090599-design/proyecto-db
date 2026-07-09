package org.example.modelos;

public class TipoUsuario {
    private int tipousuariosId;
    private String tipousuariosDescripcion;

    public TipoUsuario() {
    }

    public TipoUsuario(int tipousuariosId, String tipousuariosDescripcion) {
        this.tipousuariosId = tipousuariosId;
        this.tipousuariosDescripcion = tipousuariosDescripcion;
    }

    public int getTipousuariosId() { return tipousuariosId; }
    public void setTipousuariosId(int tipousuariosId) { this.tipousuariosId = tipousuariosId; }

    public String getTipousuariosDescripcion() { return tipousuariosDescripcion; }
    public void setTipousuariosDescripcion(String tipousuariosDescripcion) {
        this.tipousuariosDescripcion = tipousuariosDescripcion;
    }

    @Override
    public String toString() {
        return "TipoUsuario{id=" + tipousuariosId + ", descripcion='" + tipousuariosDescripcion + "'}";
    }
}
