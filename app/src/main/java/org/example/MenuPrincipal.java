package org.example;

import javax.swing.*;

public class MenuPrincipal extends JFrame {
    public MenuPrincipal() {
        setTitle("Menú Principal");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl = new JLabel("Bienvenido al Menú Principal");
        lbl.setBounds(100,100,200,30);
        add(lbl);
    }
}

