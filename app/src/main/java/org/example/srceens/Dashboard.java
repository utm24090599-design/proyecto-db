package org.example.srceens;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

import org.example.App;
import org.example.database.Rol;
import org.example.database.UsuarioDAO;
import org.example.srceens.dashboard.DashboardViewBuilder;

public class Dashboard extends App {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);
    private final JPanel homePanel = new JPanel();
    private final JPanel dashboardPanel = new JPanel(new BorderLayout());
    private final DashboardViewBuilder viewBuilder = new DashboardViewBuilder();

    public Dashboard() {
        this(null);
    }

    public Dashboard(Rol rolInicial) {
        super();
        setTitle("Dashboards por rol");
        setSize(1150, 780);
        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        buildHomePanel();
        buildDashboardPanel();

        mainPanel.add(homePanel, "home");
        mainPanel.add(dashboardPanel, "dashboard");
        getContentPane().add(mainPanel, BorderLayout.CENTER);

        if (rolInicial != null) {
            abrirDashboard(rolInicial);
        } else {
            cardLayout.show(mainPanel, "home");
        }

        revalidate();
        repaint();
    }

    public void abrirSegunLogin(String usuario, String password) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        org.example.modelos.Usuario usuarioLogueado = usuarioDAO.login(usuario, password);

        if (usuarioLogueado != null && usuarioLogueado.getRolDescripcion() != null) {
            Rol rol = Rol.desdeTexto(usuarioLogueado.getRolDescripcion());
            abrirDashboard(rol);
        } else {
            cardLayout.show(mainPanel, "home");
        }
    }

    private void buildHomePanel() {
        homePanel.setBackground(new Color(245, 248, 252));
        homePanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("Panel de control del sistema", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));

        JLabel subtitle = new JLabel("Selecciona el rol para ver su dashboard", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JPanel cards = new JPanel(new GridLayout(1, 3, 22, 22));
        cards.setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));
        cards.setOpaque(false);

        cards.add(createRoleCard("Administrador", "Ver, crear, modificar y eliminar en todas las tablas",
                Rol.ADMINISTRADOR));
        cards.add(createRoleCard("Editor", "Ver, crear y modificar en Ventas, Productos y DetalleVenta",
                Rol.EDITOR));
        cards.add(createRoleCard("Lector", "Solo lectura en las tablas permitidas", Rol.LECTOR));

        homePanel.add(title, BorderLayout.NORTH);
        homePanel.add(subtitle, BorderLayout.CENTER);
        homePanel.add(cards, BorderLayout.SOUTH);
    }

    private JButton createRoleCard(String title, String description, Rol rol) {
        JButton boton = new JButton("<html><center><b>" + title + "</b><br>" + description + "</center></html>");
        boton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        boton.setFocusPainted(false);
        boton.setBackground(new Color(62, 118, 195));
        boton.setForeground(Color.WHITE);
        boton.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        boton.addActionListener(e -> abrirDashboard(rol));
        return boton;
    }

    private void buildDashboardPanel() {
        dashboardPanel.setBackground(Color.WHITE);
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    public void abrirDashboard(Rol rol) {
        if (rol == null) {
            cardLayout.show(mainPanel, "home");
            return;
        }

        dashboardPanel.removeAll();
        dashboardPanel.setLayout(new BorderLayout(0, 15));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel();
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JButton volver = new JButton("Volver");
        volver.addActionListener(e -> {
            cardLayout.show(mainPanel, "home");
            revalidate();
            repaint();
        });

        if (rol == Rol.ADMINISTRADOR) {
            title.setText("Dashboard Administrador");
        } else if (rol == Rol.EDITOR) {
            title.setText("Dashboard Editor");
        } else {
            title.setText("Dashboard Lector");
        }

        header.add(title, BorderLayout.WEST);
        header.add(volver, BorderLayout.EAST);
        dashboardPanel.add(header, BorderLayout.NORTH);

        JPanel loadingPanel = new JPanel(new BorderLayout());
        loadingPanel.setBackground(Color.WHITE);
        JLabel loadingLabel = new JLabel("Cargando datos...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        loadingPanel.add(loadingLabel, BorderLayout.CENTER);
        dashboardPanel.add(loadingPanel, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> {
            cardLayout.show(mainPanel, "dashboard");
            revalidate();
            repaint();
        });

        new SwingWorker<JPanel, Void>() {
            @Override
            protected JPanel doInBackground() {
                return viewBuilder.crearVistaPorRol(rol);
            }

            @Override
            protected void done() {
                try {
                    JPanel vista = get();
                    dashboardPanel.remove(loadingPanel);
                    dashboardPanel.add(vista, BorderLayout.CENTER);
                } catch (Exception ex) {
                    JLabel errorLabel = new JLabel("No se pudieron cargar los datos.", SwingConstants.CENTER);
                    errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                    JPanel errorPanel = new JPanel(new BorderLayout());
                    errorPanel.setBackground(Color.WHITE);
                    errorPanel.add(errorLabel, BorderLayout.CENTER);
                    dashboardPanel.remove(loadingPanel);
                    dashboardPanel.add(errorPanel, BorderLayout.CENTER);
                } finally {
                    revalidate();
                    repaint();
                }
            }
        }.execute();
    }
}
