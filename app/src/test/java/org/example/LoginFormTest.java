package org.example;

import org.example.database.Rol;
import org.example.modelos.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LoginFormTest {

    @Test
    void debeResolverRolDesdeUsuario() {
        Usuario usuario = new Usuario();
        usuario.setRolDescripcion("editor");

        Rol rol = LoginForm.obtenerRolDesdeUsuario(usuario);

        assertEquals(Rol.EDITOR, rol);
    }

    @Test
    void debeLanzarExcepcionSiElRolNoEsValido() {
        Usuario usuario = new Usuario();
        usuario.setRolDescripcion("visitante");

        assertThrows(IllegalArgumentException.class, () -> LoginForm.obtenerRolDesdeUsuario(usuario));
    }
}
