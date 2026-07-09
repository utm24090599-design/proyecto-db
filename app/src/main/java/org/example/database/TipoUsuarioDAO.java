package org.example.database;

import org.example.modelos.TipoUsuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Catalogo de roles (tipousuarios). Es tabla de referencia: cualquier
 * usuario autenticado puede consultarla (por ejemplo, para llenar el
 * combo de roles al registrar un usuario nuevo), por eso no aplica la
 * matriz de Permisos aqui.
 */
public class TipoUsuarioDAO {

    public List<TipoUsuario> listar() {
        List<TipoUsuario> lista = new ArrayList<>();
        String query = "SELECT * FROM tipousuarios";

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

    public TipoUsuario buscarPorId(int tipousuariosId) {
        String query = "SELECT * FROM tipousuarios WHERE tipousuarios_id = ?";
        TipoUsuario encontrado = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, tipousuariosId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    encontrado = mapear(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return encontrado;
    }

    private TipoUsuario mapear(ResultSet rs) throws SQLException {
        return new TipoUsuario(
                rs.getInt("tipousuarios_id"),
                rs.getString("tipousuarios_descripcion")
        );
    }
}
