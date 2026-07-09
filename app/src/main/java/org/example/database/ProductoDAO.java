package org.example.database;

import org.example.modelos.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // INSERT - administrador y editor
    public boolean insertar(Rol rolSesion, Producto nuevo) {
        Permisos.verificar(rolSesion, Entidad.PRODUCTOS, Accion.CREAR);

        String query = "INSERT INTO productos "
                + "(producto_nombre, producto_precio, producto_existencia, categoria_id) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, nuevo.getProductoNombre());
            statement.setBigDecimal(2, nuevo.getProductoPrecio());
            statement.setInt(3, nuevo.getProductoExistencia());
            statement.setInt(4, nuevo.getCategoriaId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SELECT - todos los roles
    public List<Producto> listar(Rol rolSesion) {
        Permisos.verificar(rolSesion, Entidad.PRODUCTOS, Accion.VER);

        List<Producto> lista = new ArrayList<>();
        String query = "SELECT * FROM productos";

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

    public Producto buscarPorId(Rol rolSesion, int productoId) {
        Permisos.verificar(rolSesion, Entidad.PRODUCTOS, Accion.VER);

        String query = "SELECT * FROM productos WHERE producto_id = ?";
        Producto encontrado = null;

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, productoId);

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

    // UPDATE - administrador y editor
    public boolean actualizar(Rol rolSesion, Producto producto) {
        Permisos.verificar(rolSesion, Entidad.PRODUCTOS, Accion.MODIFICAR);

        String query = "UPDATE productos SET producto_nombre = ?, producto_precio = ?, "
                + "producto_existencia = ?, categoria_id = ? WHERE producto_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setString(1, producto.getProductoNombre());
            statement.setBigDecimal(2, producto.getProductoPrecio());
            statement.setInt(3, producto.getProductoExistencia());
            statement.setInt(4, producto.getCategoriaId());
            statement.setInt(5, producto.getProductoId());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - administrador y editor
    public boolean eliminar(Rol rolSesion, int productoId) {
        Permisos.verificar(rolSesion, Entidad.PRODUCTOS, Accion.ELIMINAR);

        String query = "DELETE FROM productos WHERE producto_id = ?";

        try (Connection con = new Conexion().getConexion();
             PreparedStatement statement = con.prepareStatement(query)) {

            statement.setInt(1, productoId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("producto_id"),
                rs.getString("producto_nombre"),
                rs.getBigDecimal("producto_precio"),
                rs.getInt("producto_existencia"),
                rs.getInt("categoria_id")
        );
    }
}
