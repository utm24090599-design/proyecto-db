package org.example.srceens.dashboard;

import java.util.ArrayList;
import java.util.List;

import org.example.database.CategoriaDAO;
import org.example.database.ClienteDAO;
import org.example.database.DetalleVentaDAO;
import org.example.database.ProductoDAO;
import org.example.database.Rol;
import org.example.database.UsuarioDAO;
import org.example.database.VentaDAO;
import org.example.modelos.Categoria;
import org.example.modelos.Cliente;
import org.example.modelos.DetalleVenta;
import org.example.modelos.Producto;
import org.example.modelos.Usuario;
import org.example.modelos.Venta;

public class DashboardService {

    public List<Usuario> getUsuarios(Rol rol) {
        try {
            return new UsuarioDAO().listar(rol);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public List<Categoria> getCategorias(Rol rol) {
        try {
            return new CategoriaDAO().listar(rol);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public List<Producto> getProductos(Rol rol) {
        try {
            return new ProductoDAO().listar(rol);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public List<Venta> getVentas(Rol rol) {
        try {
            return new VentaDAO().listar(rol);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public List<Cliente> getClientes(Rol rol) {
        try {
            return new ClienteDAO().listar(rol);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public List<DetalleVenta> getDetalleVentas(Rol rol) {
        try {
            return new DetalleVentaDAO().listar(rol);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }
}
