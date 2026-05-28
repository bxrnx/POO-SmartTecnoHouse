package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaDomotica extends JFrame {
    // Componentes que el controlador necesitará leer o escuchar
    private final JTextArea areaSensores;
    private final JTextArea areaActuadores;
    private final JButton botonRefrescar;
    private final JComboBox<String> comboActuadores;
    private final JComboBox<String> comboAcciones;
    private final JButton botonEjecutar;

    public VentanaDomotica() {
        // Configuración del JFrame base
        setTitle("Smart TecnoHouse SA - Panel IoT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Layout general

        // 1. ZONA NORTE: Título de la app
        JLabel txtTitulo = new JLabel("SISTEMA DE CONTROL DOMÓTICO", JLabel.CENTER);
        txtTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        add(txtTitulo, BorderLayout.NORTH);

        // 2. ZONA CENTRAL: Monitorización de Estado (GridLayout de 1 fila, 2 columnas)
        JPanel panelMonitor = new JPanel(new GridLayout(1, 2, 10, 10));

        areaSensores = new JTextArea(10, 25);
        areaSensores.setEditable(false);
        panelMonitor.add(new JScrollPane(areaSensores));

        areaActuadores = new JTextArea(10, 25);
        areaActuadores.setEditable(false);
        panelMonitor.add(new JScrollPane(areaActuadores));

        add(panelMonitor, BorderLayout.CENTER);

        // 3. ZONA SUR: Panel de Control Dinámico (FlowLayout secuencial)
        JPanel panelControl = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        botonRefrescar = new JButton("Actualizar Sensores");
        panelControl.add(botonRefrescar);

        panelControl.add(new JLabel("Actuador:"));
        comboActuadores = new JComboBox<>();
        panelControl.add(comboActuadores);

        panelControl.add(new JLabel("Acción:"));
        comboAcciones = new JComboBox<>();
        panelControl.add(comboAcciones);

        botonEjecutar = new JButton("Ejecutar");
        panelControl.add(botonEjecutar);

        add(panelControl, BorderLayout.SOUTH);

        // Ajustar componentes y centrar ventana en pantalla
        pack();
        setLocationRelativeTo(null);
    }

    // Getters necesarios para que el Controlador interactúe de forma desacoplada
    public JTextArea getAreaSensores() { return areaSensores; }
    public JTextArea getAreaActuadores() { return areaActuadores; }
    public JButton getBotonRefrescar() { return botonRefrescar; }
    public JComboBox<String> getComboActuadores() { return comboActuadores; }
    public JComboBox<String> getComboAcciones() { return comboAcciones; }
    public JButton getBotonEjecutar() { return botonEjecutar; }
}