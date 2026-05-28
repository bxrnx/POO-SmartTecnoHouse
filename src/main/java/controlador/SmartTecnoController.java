package controlador;

import modelo.*;
import modelo.SmartTecnoHouse;
import vista.VentanaDomotica;

import java.util.List;

public class SmartTecnoController {
    private final SmartTecnoHouse modelo;
    private final VentanaDomotica vista;

    public SmartTecnoController(SmartTecnoHouse modelo, VentanaDomotica vista) {
        this.modelo = modelo;
        this.vista = vista;

        // Inicializar los datos visuales en los JComboBox de la pantalla
        configurarSeleccionActuadores();

        // Enlazar los eventos de los botones mediante expresiones Lambda
        this.vista.getBotonRefrescar().addActionListener(e -> manejarRefrescoSensores());
        this.vista.getBotonEjecutar().addActionListener(e -> manejarEjecucionActuador());

        // Cargar los primeros textos en el JTextArea
        renderizarEstadoActual();
    }

    /**
     * Llena el JComboBox de la vista dinámicamente con los IDs de los actuadores del modelo.
     */
    private void configurarSeleccionActuadores() {
        for (Actuador a : modelo.getActuadores()) {
            vista.getComboActuadores().addItem(a.getID());
        }
        actualizarComboAcciones();

        // Escucha si el usuario cambia de actuador seleccionado para actualizar las acciones permitidas
        vista.getComboActuadores().addActionListener(e -> actualizarComboAcciones());
    }

    /**
     * Modifica el segundo JComboBox según las capacidades del actuador seleccionado (Polimorfismo).
     */
    private void actualizarComboAcciones() {
        String idSeleccionado = (String) vista.getComboActuadores().getSelectedItem();
        if (idSeleccionado == null) return;

        vista.getComboAcciones().removeAllItems();
        for (Actuador a : modelo.getActuadores()) {
            if (a.getID().equals(idSeleccionado)) {
                for (String accion : a.getAccionesPosibles()) {
                    vista.getComboAcciones().addItem(accion);
                }
                break;
            }
        }
    }

    /**
     * Captura el evento del botón de refresco, altera el modelo y redibuja.
     */
    private void manejarRefrescoSensores() {
        modelo.actualizarEstadoSensores(); // Provoca nuevas simulaciones matemáticas aleatorias

        //Patrón Strategy
        modelo.evaluarReglasDeNegocio();

        renderizarEstadoActual();
    }

    /**
     * Toma el comando visual, busca el objeto físico y altera su estado interno (Encapsulamiento).
     */
    private void manejarEjecucionActuador() {
        String idActuador = (String) vista.getComboActuadores().getSelectedItem();
        String accion = (String) vista.getComboAcciones().getSelectedItem();

        if (idActuador != null && accion != null) {
            for (Actuador a : modelo.getActuadores()) {
                if (a.getID().equals(idActuador)) {
                    a.ejecutarAccion(accion); // Despacho dinámico en tiempo de ejecución
                    break;
                }
            }
            renderizarEstadoActual();
        }
    }

    /**
     * Extrae de forma limpia la información del modelo y la inyecta en los JTextArea (Desacoplamiento).
     */
    private void renderizarEstadoActual() {
        // 1. Render de la lista homogénea de Sensores aprovechando IDispositivo (Polimorfismo)
        StringBuilder sbSensores = new StringBuilder("=== MONITOR DE SENSORES ===\n\n");
        for (Sensor s : modelo.getSensores()) {
            sbSensores.append(String.format("- %s (%s): %s\n",
                    s.getNombre(), s.getID(), s.getEstadoActual()));
        }
        vista.getAreaSensores().setText(sbSensores.toString());

        // 2. Render de la lista homogénea de Actuadores aprovechando IDispositivo (Polimorfismo)
        StringBuilder sbActuadores = new StringBuilder("=== MONITOR DE ACTUADORES ===\n\n");
        for (Actuador a : modelo.getActuadores()) {
            sbActuadores.append(String.format("- %s (%s): [%s]\n",
                    a.getNombre(), a.getID(), a.getEstadoActual()));
        }
        vista.getAreaActuadores().setText(sbActuadores.toString());
    }
}