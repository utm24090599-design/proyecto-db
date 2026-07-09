package org.example.database;

import org.example.modelos.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // INSERT - solo administrador
    public boolean insertar(Rol rolSesion, Cliente nuevo) {
        Permisos.verificar(rolSesion, Entidad.CLIENTES, Accion.CREAR);

        String query = "INSERT INTO clientes (cliente_nombre, cliente_telefono, cliente_correo) "
                + "VALUES (?, ?, ?)";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, nuevo.getClienteNombre());
            statement.setString(2, nuevo.getClienteTelefono());
            statement.setString(3, nuevo.getClienteCorreo());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SELECT - todos los roles
    public List<Cliente> listar(Rol rolSesion) {
        Permisos.verificar(rolSesion, Entidad.CLIENTES, Accion.VER);

        List<Cliente> lista = new ArrayList<>();
        String query = "SELECT * FROM clientes";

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

    public Cliente buscarPorId(Rol rolSesion, int clienteId) {
        Permisos.verificar(rolSesion, Entidad.CLIENTES, Accion.VER);

        String query = "SELECT * FROM clientes WHERE cliente_id = ?";
        Cliente encontrado = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, clienteId);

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

    // UPDATE - solo administrador
    public boolean actualizar(Rol rolSesion, Cliente cliente) {
        Permisos.verificar(rolSesion, Entidad.CLIENTES, Accion.MODIFICAR);

        String query = "UPDATE clientes SET cliente_nombre = ?, cliente_telefono = ?, cliente_correo = ? "
                + "WHERE cliente_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, cliente.getClienteNombre());
            statement.setString(2, cliente.getClienteTelefono());
            statement.setString(3, cliente.getClienteCorreo());
            statement.setInt(4, cliente.getClienteId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - solo administrador
    public boolean eliminar(Rol rolSesion, int clienteId) {
        Permisos.verificar(rolSesion, Entidad.CLIENTES, Accion.ELIMINAR);

        String query = "DELETE FROM clientes WHERE cliente_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, clienteId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getInt("cliente_id"),
                rs.getString("cliente_nombre"),
                rs.getString("cliente_telefono"),
                rs.getString("cliente_correo")
        );
    }
}
