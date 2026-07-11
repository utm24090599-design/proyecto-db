package org.example.srceens;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.example.App;

public class Dashboard extends App {
    private final String[] columnas = { "Nombre", "Correo", "Nikname", "Tipo de Usuario" };
    private final DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
    private final JTable tabla = new JTable(modeloTabla);
    private final JScrollPane sp = new JScrollPane(tabla);

    public Dashboard() {
        super();

        sp.setBounds(10, 10, 760, 400);
        add(sp);
        
        showUsers();
    }

    public void showUsers() {
        modeloTabla.setRowCount(0);
        List<Usuarios> usuarios = new ArrayList<Usuarios>();

        for (int i = 0; i < 5; i++) {
            usuarios.add(new Usuarios("Si" + i, "No" + i, "To" + i, "Yes" + i));
        }

        for (Usuarios u : usuarios) {
            // Creamos un array con los atributos de tu objeto Usuarios en el orden de las
            // columnas
            Object[] fila = {
                    u.getNombre(),
                    u.getCorreo(),
                    u.getNikname(),
                    u.getTipo_de_usuario()
            };

            // Agregamos la fila al modelo. Swing se encarga de refrescar la pantalla
            // automáticamente
            modeloTabla.addRow(fila);
        }
    }

    public void show() {
        modeloTabla.setRowCount(0);
        List<Usuarios> usuarios = new ArrayList<Usuarios>();

        for (int i = 0; i < 5; i++) {
            usuarios.add(new Usuarios("Si" + i, "No" + i, "To" + i, "Yes" + i));
        }

        for (Usuarios u : usuarios) {
            // Creamos un array con los atributos de tu objeto Usuarios en el orden de las
            // columnas
            Object[] fila = {
                    u.getNombre(),
                    u.getCorreo(),
                    u.getNikname(),
                    u.getTipo_de_usuario()
            };

            // Agregamos la fila al modelo. Swing se encarga de refrescar la pantalla
            // automáticamente
            modeloTabla.addRow(fila);
        }
    }
}
