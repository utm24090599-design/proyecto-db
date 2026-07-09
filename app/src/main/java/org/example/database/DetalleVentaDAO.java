package org.example.database;

import org.example.modelos.DetalleVenta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DetalleVentaDAO {

    // INSERT - solo administrador
    public boolean insertar(Rol rolSesion, DetalleVenta nuevo) {
        Permisos.verificar(rolSesion, Entidad.DETALLE_VENTA, Accion.CREAR);

        String query = "INSERT INTO detalleventa "
                + "(detalleventa_cantidad, detalleventa_precio, detalleventa_subtotal, producto_id, venta_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, nuevo.getDetalleventaCantidad());
            statement.setBigDecimal(2, nuevo.getDetalleventaPrecio());
            statement.setBigDecimal(3, nuevo.getDetalleventaSubtotal());
            statement.setInt(4, nuevo.getProductoId());
            statement.setInt(5, nuevo.getVentaId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SELECT - todos los roles
    public List<DetalleVenta> listar(Rol rolSesion) {
        Permisos.verificar(rolSesion, Entidad.DETALLE_VENTA, Accion.VER);

        List<DetalleVenta> lista = new ArrayList<>();
        String query = "SELECT * FROM detalleventa";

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

    public List<DetalleVenta> listarPorVenta(Rol rolSesion, int ventaId) {
        Permisos.verificar(rolSesion, Entidad.DETALLE_VENTA, Accion.VER);

        List<DetalleVenta> lista = new ArrayList<>();
        String query = "SELECT * FROM detalleventa WHERE venta_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, ventaId);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // UPDATE - solo administrador
    public boolean actualizar(Rol rolSesion, DetalleVenta detalle) {
        Permisos.verificar(rolSesion, Entidad.DETALLE_VENTA, Accion.MODIFICAR);

        String query = "UPDATE detalleventa SET detalleventa_cantidad = ?, detalleventa_precio = ?, "
                + "detalleventa_subtotal = ?, producto_id = ?, venta_id = ? WHERE detalleventa_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, detalle.getDetalleventaCantidad());
            statement.setBigDecimal(2, detalle.getDetalleventaPrecio());
            statement.setBigDecimal(3, detalle.getDetalleventaSubtotal());
            statement.setInt(4, detalle.getProductoId());
            statement.setInt(5, detalle.getVentaId());
            statement.setInt(6, detalle.getDetalleventaId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - solo administrador
    public boolean eliminar(Rol rolSesion, int detalleventaId) {
        Permisos.verificar(rolSesion, Entidad.DETALLE_VENTA, Accion.ELIMINAR);

        String query = "DELETE FROM detalleventa WHERE detalleventa_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, detalleventaId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private DetalleVenta mapear(ResultSet rs) throws SQLException {
        return new DetalleVenta(
                rs.getInt("detalleventa_id"),
                rs.getInt("detalleventa_cantidad"),
                rs.getBigDecimal("detalleventa_precio"),
                rs.getBigDecimal("detalleventa_subtotal"),
                rs.getInt("producto_id"),
                rs.getInt("venta_id")
        );
    }
}
