package org.example.srceens;

public class Usuarios {

    private String nombre;
    private String correo;
    private String nikname;
    private String tipo_de_usuario;

    public Usuarios() {
    }

    public Usuarios(String nombre,
            String correo,
            String nikname,
            String tipo_de_usuario) {
        super();
        this.nombre = nombre;
        this.correo = correo;
        this.nikname = nikname;
        this.tipo_de_usuario = tipo_de_usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNikname() {
        return nikname;
    }

    public void setNikname(String nikname) {
        this.nikname = nikname;
    }

    public String getTipo_de_usuario() {
        return tipo_de_usuario;
    }

    public void setTipo_de_usuario(String tipo_de_usuario) {
        this.tipo_de_usuario = tipo_de_usuario;
    }

  

}
