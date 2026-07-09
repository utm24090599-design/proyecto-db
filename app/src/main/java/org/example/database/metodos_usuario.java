package org.example.database;

import org.example.modelos.Usuario;

/**
 * Se mantiene esta clase por compatibilidad con el nombre original del
 * proyecto. La logica real de login vive en UsuarioDAO.
 */
public class metodos_usuario {

    public boolean validar_usuario(String usuario, String contraseña) {
        Usuario encontrado = new UsuarioDAO().login(usuario, contraseña);
        return encontrado != null;
    }
}
