package org.example.srceens.dashboard;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.example.database.Rol;
import org.example.modelos.Categoria;
import org.example.modelos.Cliente;
import org.example.modelos.DetalleVenta;
import org.example.modelos.Producto;
import org.example.modelos.Usuario;
import org.example.modelos.Venta;

public class DashboardViewBuilder {
    private final DashboardService service = new DashboardService();

    public JPanel crearVistaPorRol(Rol rol) {
        if (rol == Rol.ADMINISTRADOR) {
            return crearVistaAdministrador();
        }
        if (rol == Rol.EDITOR) {
            return crearVistaEditor();
        }
        return crearVistaLector();
    }

    public JPanel crearVistaAdministrador() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);

        JLabel permisos = new JLabel("Permisos: ver, crear, modificar y eliminar en todas las tablas");
        permisos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        permisos.setForeground(new Color(80, 80, 80));

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Usuarios", crearTablaUsuarios(Rol.ADMINISTRADOR));
        tabs.addTab("Categorías", crearTablaCategorias(Rol.ADMINISTRADOR));
        tabs.addTab("Productos", crearTablaProductos(Rol.ADMINISTRADOR));
        tabs.addTab("Ventas", crearTablaVentas(Rol.ADMINISTRADOR));
        tabs.addTab("Clientes", crearTablaClientes(Rol.ADMINISTRADOR));
        tabs.addTab("Detalle Venta", crearTablaDetalleVenta(Rol.ADMINISTRADOR));

        panel.add(permisos, BorderLayout.NORTH);
        panel.add(tabs, BorderLayout.CENTER);
        return panel;
    }

    public JPanel crearVistaEditor() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);

        JLabel permisos = new JLabel("Permisos: ver, crear y modificar en Ventas, Productos y DetalleVenta");
        permisos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        permisos.setForeground(new Color(80, 80, 80));

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Ventas", crearTablaVentas(Rol.EDITOR));
        tabs.addTab("Productos", crearTablaProductos(Rol.EDITOR));
        tabs.addTab("Detalle Venta", crearTablaDetalleVenta(Rol.EDITOR));

        panel.add(permisos, BorderLayout.NORTH);
        panel.add(tabs, BorderLayout.CENTER);
        return panel;
    }

    public JPanel crearVistaLector() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);

        JLabel permisos = new JLabel("Permisos: solo lectura en Categorías, Productos, Ventas y DetalleVenta");
        permisos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        permisos.setForeground(new Color(80, 80, 80));

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Categorías", crearTablaCategorias(Rol.LECTOR));
        tabs.addTab("Productos", crearTablaProductos(Rol.LECTOR));
        tabs.addTab("Ventas", crearTablaVentas(Rol.LECTOR));
        tabs.addTab("Detalle Venta", crearTablaDetalleVenta(Rol.LECTOR));

        panel.add(permisos, BorderLayout.NORTH);
        panel.add(tabs, BorderLayout.CENTER);
        return panel;
    }

    private JScrollPane crearTablaUsuarios(Rol rol) {
        List<Usuario> usuarios = service.getUsuarios(rol);
        String[] columnas = { "ID", "Nombre", "Correo", "Usuario", "Rol" };
        List<Object[]> filas = new ArrayList<>();
        for (Usuario u : usuarios) {
            filas.add(new Object[] { u.getUsuarioId(), u.getUsuarioNombre(), u.getUsuarioCorreo(),
                    u.getUsuarioUsuario(), u.getRolDescripcion() });
        }
        return construirTabla(columnas, filas);
    }

    private JScrollPane crearTablaCategorias(Rol rol) {
        List<Categoria> categorias = service.getCategorias(rol);
        String[] columnas = { "ID", "Nombre" };
        List<Object[]> filas = new ArrayList<>();
        for (Categoria c : categorias) {
            filas.add(new Object[] { c.getCategoriaId(), c.getCategoriaNombre() });
        }
        return construirTabla(columnas, filas);
    }

    private JScrollPane crearTablaProductos(Rol rol) {
        List<Producto> productos = service.getProductos(rol);
        String[] columnas = { "ID", "Nombre", "Precio", "Existencia", "Categoría" };
        List<Object[]> filas = new ArrayList<>();
        for (Producto p : productos) {
            filas.add(new Object[] { p.getProductoId(), p.getProductoNombre(), p.getProductoPrecio(),
                    p.getProductoExistencia(), p.getCategoriaId() });
        }
        return construirTabla(columnas, filas);
    }

    private JScrollPane crearTablaVentas(Rol rol) {
        List<Venta> ventas = service.getVentas(rol);
        String[] columnas = { "ID", "Fecha", "Total", "Usuario", "Cliente" };
        List<Object[]> filas = new ArrayList<>();
        for (Venta v : ventas) {
            filas.add(new Object[] { v.getVentaId(), v.getVentaFecha(), v.getVentaTotal(), v.getUsuarioId(),
                    v.getClienteId() });
        }
        return construirTabla(columnas, filas);
    }

    private JScrollPane crearTablaClientes(Rol rol) {
        List<Cliente> clientes = service.getClientes(rol);
        String[] columnas = { "ID", "Nombre", "Teléfono", "Correo" };
        List<Object[]> filas = new ArrayList<>();
        for (Cliente c : clientes) {
            filas.add(new Object[] { c.getClienteId(), c.getClienteNombre(), c.getClienteTelefono(),
                    c.getClienteCorreo() });
        }
        return construirTabla(columnas, filas);
    }

    private JScrollPane crearTablaDetalleVenta(Rol rol) {
        List<DetalleVenta> detalles = service.getDetalleVentas(rol);
        String[] columnas = { "ID", "Cantidad", "Precio", "Subtotal", "Producto", "Venta" };
        List<Object[]> filas = new ArrayList<>();
        for (DetalleVenta d : detalles) {
            filas.add(new Object[] { d.getDetalleventaId(), d.getDetalleventaCantidad(), d.getDetalleventaPrecio(),
                    d.getDetalleventaSubtotal(), d.getProductoId(), d.getVentaId() });
        }
        return construirTabla(columnas, filas);
    }

    private JScrollPane construirTabla(String[] columnas, List<Object[]> filas) {
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Object[] fila : filas) {
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        tabla.setFillsViewportHeight(true);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setAutoCreateRowSorter(true);
        return new JScrollPane(tabla);
    }
}
