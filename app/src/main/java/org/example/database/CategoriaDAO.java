package org.example.database;

import org.example.modelos.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    // INSERT - administrador y editor
    public boolean insertar(Rol rolSesion, Categoria nueva) {
        Permisos.verificar(rolSesion, Entidad.CATEGORIAS, Accion.CREAR);

        String query = "INSERT INTO categorias (categoria_nombre) VALUES (?)";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, nueva.getCategoriaNombre());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SELECT - todos los roles
    public List<Categoria> listar(Rol rolSesion) {
        Permisos.verificar(rolSesion, Entidad.CATEGORIAS, Accion.VER);

        List<Categoria> lista = new ArrayList<>();
        String query = "SELECT * FROM categorias";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Categoria buscarPorId(Rol rolSesion, int categoriaId) {
        Permisos.verificar(rolSesion, Entidad.CATEGORIAS, Accion.VER);

        String query = "SELECT * FROM categorias WHERE categoria_id = ?";
        Categoria encontrada = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, categoriaId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    encontrada = mapear(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return encontrada;
    }

    // UPDATE - administrador y editor
    public boolean actualizar(Rol rolSesion, Categoria categoria) {
        Permisos.verificar(rolSesion, Entidad.CATEGORIAS, Accion.MODIFICAR);

        String query = "UPDATE categorias SET categoria_nombre = ? WHERE categoria_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, categoria.getCategoriaNombre());
            statement.setInt(2, categoria.getCategoriaId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - administrador y editor
    public boolean eliminar(Rol rolSesion, int categoriaId) {
        Permisos.verificar(rolSesion, Entidad.CATEGORIAS, Accion.ELIMINAR);

        String query = "DELETE FROM categorias WHERE categoria_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, categoriaId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Categoria mapear(ResultSet rs) throws SQLException {
        return new Categoria(
                rs.getInt("categoria_id"),
                rs.getString("categoria_nombre")
        );
    }
}
