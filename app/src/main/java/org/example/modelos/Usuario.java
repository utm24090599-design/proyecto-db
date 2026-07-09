package org.example.modelos;

public class Usuario {
    private int usuarioId;
    private String usuarioNombre;
    private String usuarioCorreo;
    private String usuarioUsuario;
    private String usuarioContraseña;
    private int tipousuariosId;

    // Se llena al hacer login (join con tipousuarios), no es una columna propia.
    private String rolDescripcion;

    public Usuario() {
    }

    public Usuario(int usuarioId, String usuarioNombre, String usuarioCorreo,
                    String usuarioUsuario, String usuarioContraseña, int tipousuariosId) {
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
        this.usuarioCorreo = usuarioCorreo;
        this.usuarioUsuario = usuarioUsuario;
        this.usuarioContraseña = usuarioContraseña;
        this.tipousuariosId = tipousuariosId;
    }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getUsuarioCorreo() { return usuarioCorreo; }
    public void setUsuarioCorreo(String usuarioCorreo) { this.usuarioCorreo = usuarioCorreo; }

    public String getUsuarioUsuario() { return usuarioUsuario; }
    public void setUsuarioUsuario(String usuarioUsuario) { this.usuarioUsuario = usuarioUsuario; }

    public String getUsuarioContraseña() { return usuarioContraseña; }
    public void setUsuarioContraseña(String usuarioContraseña) { this.usuarioContraseña = usuarioContraseña; }

    public int getTipousuariosId() { return tipousuariosId; }
    public void setTipousuariosId(int tipousuariosId) { this.tipousuariosId = tipousuariosId; }

    public String getRolDescripcion() { return rolDescripcion; }
    public void setRolDescripcion(String rolDescripcion) { this.rolDescripcion = rolDescripcion; }

    @Override
    public String toString() {
        return "Usuario{id=" + usuarioId + ", usuario='" + usuarioUsuario + "', rol='" + rolDescripcion + "'}";
    }
}
