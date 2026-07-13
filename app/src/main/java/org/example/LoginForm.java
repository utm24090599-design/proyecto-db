package org.example;

import javax.swing.*;

import org.example.database.Conexion;
import org.example.database.Rol;
import org.example.database.UsuarioDAO;
import org.example.modelos.Usuario;
import org.example.srceens.Dashboard;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginForm extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContraseña;
    private JButton btnIngresar;
    private JButton btnIrRegistro;
    private JPanel panelLogin;
    private JPanel panelRegistro;
    private JTextField txtNombreRegistro;
    private JTextField txtCorreoRegistro;
    private JTextField txtUsuarioRegistro;
    private JPasswordField txtPasswordRegistro;

    public LoginForm() {
        setTitle("Login Sistema de Ventas");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new CardLayout());

        panelLogin = crearPanelLogin();
        panelRegistro = crearPanelRegistro();

        add(panelLogin, "login");
        add(panelRegistro, "registro");

        ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "login");
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelLogin() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(240, 240, 240));

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30, 30, 80, 25);
        panel.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(120, 30, 120, 25);
        panel.add(txtUsuario);

        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setBounds(30, 70, 80, 25);
        panel.add(lblContraseña);

        txtContraseña = new JPasswordField();
        txtContraseña.setBounds(120, 70, 120, 25);
        panel.add(txtContraseña);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(100, 110, 100, 25);
        btnIngresar.addActionListener(e -> validarLogin());
        panel.add(btnIngresar);

        btnIrRegistro = new JButton("Ir a registro");
        btnIrRegistro.setBounds(100, 150, 140, 25);
        btnIrRegistro.addActionListener(e -> mostrarRegistro());
        panel.add(btnIrRegistro);

        return panel;
    }

    private JPanel crearPanelRegistro() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(240, 240, 240));

        JLabel lblTitulo = new JLabel("Registro");
        lblTitulo.setBounds(150, 20, 200, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 70, 80, 25);
        panel.add(lblNombre);

        txtNombreRegistro = new JTextField();
        txtNombreRegistro.setBounds(120, 70, 200, 25);
        panel.add(txtNombreRegistro);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(30, 110, 80, 25);
        panel.add(lblCorreo);

        txtCorreoRegistro = new JTextField();
        txtCorreoRegistro.setBounds(120, 110, 200, 25);
        panel.add(txtCorreoRegistro);

        JLabel lblUsuarioRegistro = new JLabel("Usuario:");
        lblUsuarioRegistro.setBounds(30, 150, 80, 25);
        panel.add(lblUsuarioRegistro);

        txtUsuarioRegistro = new JTextField();
        txtUsuarioRegistro.setBounds(120, 150, 200, 25);
        panel.add(txtUsuarioRegistro);

        JLabel lblPasswordRegistro = new JLabel("Contraseña:");
        lblPasswordRegistro.setBounds(30, 190, 80, 25);
        panel.add(lblPasswordRegistro);

        txtPasswordRegistro = new JPasswordField();
        txtPasswordRegistro.setBounds(120, 190, 200, 25);
        panel.add(txtPasswordRegistro);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(120, 240, 120, 25);
        btnRegistrar.addActionListener(e -> registrarUsuario());
        panel.add(btnRegistrar);

        JButton btnVolverLogin = new JButton("Volver al login");
        btnVolverLogin.setBounds(120, 280, 140, 25);
        btnVolverLogin.addActionListener(e -> mostrarLogin());
        panel.add(btnVolverLogin);

        return panel;
    }

    private void mostrarRegistro() {
        ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "registro");
    }

    private void mostrarLogin() {
        ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "login");
    }

    private void registrarUsuario() {
        String nombre = txtNombreRegistro.getText().trim();
        String correo = txtCorreoRegistro.getText().trim();
        String usuario = txtUsuarioRegistro.getText().trim();
        String password = String.valueOf(txtPasswordRegistro.getPassword()).trim();

        if (nombre.isEmpty() || correo.isEmpty() || usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos");
            return;
        }

        String sql = "INSERT INTO usuarios (usuario_nombre, usuario_correo, usuario_usuario, usuario_contraseña, tipousuarios_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            int tipousuariosId = obtenerTipoUsuarioIdPorDescripcion(conn, "lector");
            if (tipousuariosId == -1) {
                JOptionPane.showMessageDialog(this, "No se encontró el rol lector en la base de datos.");
                return;
            }

            stmt.setString(1, nombre);
            stmt.setString(2, correo);
            stmt.setString(3, usuario);
            stmt.setString(4, password);
            stmt.setInt(5, tipousuariosId);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(this, "Registro correcto. Ya puedes iniciar sesión.");
                limpiarCamposRegistro();
                mostrarLogin();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar el usuario.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage());
        }
    }

    private int obtenerTipoUsuarioIdPorDescripcion(Connection conn, String descripcion) throws SQLException {
        String sql = "SELECT tipousuarios_id FROM tipousuarios WHERE tipousuarios_descripcion = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, descripcion);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("tipousuarios_id");
                }
            }
        }

        return -1;
    }

    private void limpiarCamposRegistro() {
        txtNombreRegistro.setText("");
        txtCorreoRegistro.setText("");
        txtUsuarioRegistro.setText("");
        txtPasswordRegistro.setText("");
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText().trim();
        String contraseña = String.valueOf(txtContraseña.getPassword());

        if (usuario.isEmpty() || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debes ingresar usuario y contraseña");
            return;
        }

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuarioLogueado = usuarioDAO.login(usuario, contraseña);

        if (usuarioLogueado != null && usuarioLogueado.getRolDescripcion() != null) {
            Rol rol = obtenerRolDesdeUsuario(usuarioLogueado);
            JOptionPane.showMessageDialog(this, "Acceso correcto. Bienvenido " + usuarioLogueado.getUsuarioNombre());
            new Dashboard(rol).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }

    public static Rol obtenerRolDesdeUsuario(Usuario usuario) {
        if (usuario == null || usuario.getRolDescripcion() == null || usuario.getRolDescripcion().isBlank()) {
            throw new IllegalArgumentException("No se pudo determinar el rol del usuario");
        }
        return Rol.desdeTexto(usuario.getRolDescripcion());
    }
}
