package org.example;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JToggleButton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.example.database.Conexion;

public class register extends JFrame {

    // Campos
    JTextField txtName;
    JTextField txtLastName;
    JTextField txtEmail;
    JTextField txtUser;

    JPasswordField txtPassword;
    JPasswordField txtConfirmPassword;

    JButton btnRegister;
    JButton btnCancel;

    public register() {

        // Configuración de la ventana
        setTitle("User Register");
        setSize(1366, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(34, 40, 49));

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(450, 50, 450, 600);
        panel.setBackground(new Color(57, 62, 70));

        //---------------- TITULO ----------------

        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBounds(120, 20, 250, 30);

        //---------------- NAME ----------------

        JLabel lblName = new JLabel("Name");
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(50, 80, 150, 20);

        txtName = new JTextField();
        txtName.setBounds(50, 105, 350, 30);

        //---------------- LAST NAME ----------------

        JLabel lblLastName = new JLabel("Last Name");
        lblLastName.setForeground(Color.WHITE);
        lblLastName.setBounds(50, 145, 150, 20);

        txtLastName = new JTextField();
        txtLastName.setBounds(50, 170, 350, 30);

        //---------------- EMAIL ----------------

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(50, 210, 150, 20);

        txtEmail = new JTextField();
        txtEmail.setBounds(50, 235, 350, 30);

        //---------------- USERNAME ----------------

        JLabel lblUser = new JLabel("Username");
        lblUser.setForeground(Color.WHITE);
        lblUser.setBounds(50, 275, 150, 20);

        txtUser = new JTextField();
        txtUser.setBounds(50, 300, 350, 30);

        //---------------- PASSWORD ----------------

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(50, 340, 150, 20);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(50, 365, 350, 30);

        JToggleButton btnShowPassword = new JToggleButton("Show1");
        btnShowPassword.setBounds(315, 470, 85, 25);

        //---------------- CONFIRM PASSWORD ----------------

        JLabel lblConfirm = new JLabel("Confirm Password");
        lblConfirm.setForeground(Color.WHITE);
        lblConfirm.setBounds(50, 405, 150, 20);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(50, 430, 350, 30);

        //---------------- BOTONES ----------------

        btnRegister = new JButton("Register");
        btnRegister.setBounds(60, 510, 140, 40);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(250, 510, 140, 40);

         JButton btnLog = new JButton("If you already have an account log instead");
         btnLog.setBounds(60, 560, 270, 30);

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String nombre = txtName.getText().trim();
                String apellido = txtLastName.getText().trim();
                String correo = txtEmail.getText().trim();
                String usuario = txtUser.getText().trim();
                String password = new String(txtPassword.getPassword());
                String confirmPassword = new String(txtConfirmPassword.getPassword());

                // Validaciones básicas
                if (nombre.isEmpty() || apellido.isEmpty() || correo.isEmpty()
                        || usuario.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");
                    return;
                }

                // Se combina nombre + apellido para el campo "nombre" de la tabla
                String nombreCompleto = nombre + " " + apellido;

                boolean exito = registrarUsuario(nombreCompleto, usuario, correo, password);

                if (exito) {
                    JOptionPane.showMessageDialog(null, "El registro ha sido registrado");
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(null, "Ocurrió un error al registrar el usuario");
                }
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                limpiarCampos();
            }
        });

        //==================================================

        panel.add(title);

        panel.add(lblName);
        panel.add(txtName);

        panel.add(lblLastName);
        panel.add(txtLastName);

        panel.add(lblEmail);
        panel.add(txtEmail);

        panel.add(lblUser);
        panel.add(txtUser);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(lblConfirm);
        panel.add(txtConfirmPassword);

        panel.add(btnRegister);
        panel.add(btnCancel);
        panel.add(btnLog);

        add(panel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void limpiarCampos() {
        txtName.setText("");
        txtLastName.setText("");
        txtEmail.setText("");
        txtUser.setText("");
        txtPassword.setText("");
        txtConfirmPassword.setText("");
    }

    private boolean registrarUsuario(String nombreCompleto, String usuario, String correo, String contrasena) {
        String sql = "INSERT INTO usuarios (usuario_nombre, usuario_correo, usuario_usuario, usuario_contraseña, tipousuarios_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        new Conexion();
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (conn == null) {
                JOptionPane.showMessageDialog(this, "No se pudo establecer la conexión con la base de datos.");
                return false;
            }

            int tipousuariosId = obtenerTipoUsuarioIdPorDescripcion(conn, "lector");
            if (tipousuariosId == -1) {
                JOptionPane.showMessageDialog(this, "No se encontró el rol lector en la base de datos.");
                return false;
            }

            stmt.setString(1, nombreCompleto);
            stmt.setString(2, correo);
            stmt.setString(3, usuario);
            stmt.setString(4, contrasena);
            stmt.setInt(5, tipousuariosId);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error de conexión con la base de datos:\n" + ex.getMessage());
            return false;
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

    // public static void main(String[] args) {
    //     // new register();
    // }
}