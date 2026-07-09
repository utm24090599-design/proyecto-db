package org.example.database;

import org.example.modelos.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    // INSERT - solo administrador
    public boolean insertar(Rol rolSesion, Venta nueva) {
        Permisos.verificar(rolSesion, Entidad.VENTAS, Accion.CREAR);

        String query = "INSERT INTO ventas (venta_fecha, venta_total, usuario_id, cliente_id) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setDate(1, nueva.getVentaFecha());
            statement.setBigDecimal(2, nueva.getVentaTotal());
            statement.setInt(3, nueva.getUsuarioId());
            statement.setInt(4, nueva.getClienteId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SELECT - todos los roles
    public List<Venta> listar(Rol rolSesion) {
        Permisos.verificar(rolSesion, Entidad.VENTAS, Accion.VER);

        List<Venta> lista = new ArrayList<>();
        String query = "SELECT * FROM ventas";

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

    public Venta buscarPorId(Rol rolSesion, int ventaId) {
        Permisos.verificar(rolSesion, Entidad.VENTAS, Accion.VER);

        String query = "SELECT * FROM ventas WHERE venta_id = ?";
        Venta encontrada = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, ventaId);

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

    // UPDATE - solo administrador
    public boolean actualizar(Rol rolSesion, Venta venta) {
        Permisos.verificar(rolSesion, Entidad.VENTAS, Accion.MODIFICAR);

        String query = "UPDATE ventas SET venta_fecha = ?, venta_total = ?, usuario_id = ?, "
                + "cliente_id = ? WHERE venta_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setDate(1, venta.getVentaFecha());
            statement.setBigDecimal(2, venta.getVentaTotal());
            statement.setInt(3, venta.getUsuarioId());
            statement.setInt(4, venta.getClienteId());
            statement.setInt(5, venta.getVentaId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - solo administrador
    public boolean eliminar(Rol rolSesion, int ventaId) {
        Permisos.verificar(rolSesion, Entidad.VENTAS, Accion.ELIMINAR);

        String query = "DELETE FROM ventas WHERE venta_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, ventaId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Venta mapear(ResultSet rs) throws SQLException {
        return new Venta(
                rs.getInt("venta_id"),
                rs.getDate("venta_fecha"),
                rs.getBigDecimal("venta_total"),
                rs.getInt("usuario_id"),
                rs.getInt("cliente_id")
        );
    }
}
