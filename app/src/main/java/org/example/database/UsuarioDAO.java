package org.example.database;

import org.example.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ---------------------------------------------------------------
    // LOGIN (select para validar usuario y contraseña) - sin permisos,
    // porque todavia no hay sesion iniciada. Se hace JOIN con
    // tipousuarios para traer el rol (tipousuarios_descripcion).
    // ---------------------------------------------------------------
    public Usuario login(String usuarioUsuario, String contraseña) {
        String query = "SELECT u.*, t.tipousuarios_descripcion "
                + "FROM usuarios u "
                + "JOIN tipousuarios t ON u.tipousuarios_id = t.tipousuarios_id "
                + "WHERE u.usuario_usuario = ? AND u.usuario_contraseña = ?";

        Usuario encontrado = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, usuarioUsuario);
            statement.setString(2, contraseña);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    encontrado = mapear(rs);
                    encontrado.setRolDescripcion(rs.getString("tipousuarios_descripcion"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return encontrado;
    }

    // ---------------------------------------------------------------
    // INSERT (registrar) - solo ADMINISTRADOR
    // ---------------------------------------------------------------
    public boolean insertar(Rol rolSesion, Usuario nuevo) {
        Permisos.verificar(rolSesion, Entidad.USUARIOS, Accion.CREAR);

        String query = "INSERT INTO usuarios "
                + "(usuario_nombre, usuario_correo, usuario_usuario, usuario_contraseña, tipousuarios_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, nuevo.getUsuarioNombre());
            statement.setString(2, nuevo.getUsuarioCorreo());
            statement.setString(3, nuevo.getUsuarioUsuario());
            statement.setString(4, nuevo.getUsuarioContraseña());
            statement.setInt(5, nuevo.getTipousuariosId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---------------------------------------------------------------
    // SELECT (ver) - todos los roles pueden ver
    // ---------------------------------------------------------------
    public List<Usuario> listar(Rol rolSesion) {
        Permisos.verificar(rolSesion, Entidad.USUARIOS, Accion.VER);

        List<Usuario> lista = new ArrayList<>();
        String query = "SELECT u.*, t.tipousuarios_descripcion "
                + "FROM usuarios u "
                + "JOIN tipousuarios t ON u.tipousuarios_id = t.tipousuarios_id";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                Usuario u = mapear(rs);
                u.setRolDescripcion(rs.getString("tipousuarios_descripcion"));
                lista.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Usuario buscarPorId(Rol rolSesion, int usuarioId) {
        Permisos.verificar(rolSesion, Entidad.USUARIOS, Accion.VER);

        String query = "SELECT u.*, t.tipousuarios_descripcion "
                + "FROM usuarios u "
                + "JOIN tipousuarios t ON u.tipousuarios_id = t.tipousuarios_id "
                + "WHERE u.usuario_id = ?";

        Usuario encontrado = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, usuarioId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    encontrado = mapear(rs);
                    encontrado.setRolDescripcion(rs.getString("tipousuarios_descripcion"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return encontrado;
    }

    // ---------------------------------------------------------------
    // UPDATE (modificar) - solo ADMINISTRADOR
    // ---------------------------------------------------------------
    public boolean actualizar(Rol rolSesion, Usuario usuario) {
        Permisos.verificar(rolSesion, Entidad.USUARIOS, Accion.MODIFICAR);

        String query = "UPDATE usuarios SET usuario_nombre = ?, usuario_correo = ?, "
                + "usuario_usuario = ?, usuario_contraseña = ?, tipousuarios_id = ? "
                + "WHERE usuario_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, usuario.getUsuarioNombre());
            statement.setString(2, usuario.getUsuarioCorreo());
            statement.setString(3, usuario.getUsuarioUsuario());
            statement.setString(4, usuario.getUsuarioContraseña());
            statement.setInt(5, usuario.getTipousuariosId());
            statement.setInt(6, usuario.getUsuarioId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---------------------------------------------------------------
    // DELETE (eliminar) - solo ADMINISTRADOR
    // ---------------------------------------------------------------
    public boolean eliminar(Rol rolSesion, int usuarioId) {
        Permisos.verificar(rolSesion, Entidad.USUARIOS, Accion.ELIMINAR);

        String query = "DELETE FROM usuarios WHERE usuario_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, usuarioId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("usuario_id"),
                rs.getString("usuario_nombre"),
                rs.getString("usuario_correo"),
                rs.getString("usuario_usuario"),
                rs.getString("usuario_contraseña"),
                rs.getInt("tipousuarios_id")
        );
    }
}
