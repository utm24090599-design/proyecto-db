package org.example;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginForm extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContraseña;
    private JButton btnIngresar;

    public LoginForm() {
        setTitle("Login Sistema de Ventas");
        setSize(300,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30,30,80,25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(120,30,120,25);
        add(txtUsuario);

        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setBounds(30,70,80,25);
        add(lblContraseña);

        txtContraseña = new JPasswordField();
        txtContraseña.setBounds(120,70,120,25);
        add(txtContraseña);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(100,110,100,25);
        add(btnIngresar);

        btnIngresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                validarLogin();
            }
        });
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText();
        String contraseña = String.valueOf(txtContraseña.getPassword());

        try (Connection con = ConexionBD.conectar()) {
            String sql = "SELECT * FROM usuarios WHERE usuario=? AND contraseña=?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contraseña);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Acceso correcto. Bienvenido " + usuario);
                new MenuPrincipal().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}
