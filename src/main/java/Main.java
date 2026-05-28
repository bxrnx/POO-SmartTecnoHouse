import controlador.SmartTecnoController;
import modelo.SmartTecnoHouse;
import vista.VentanaDomotica;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SmartTecnoHouse modelo = SmartTecnoHouse.getInstancia();
            VentanaDomotica vista = new VentanaDomotica();
            new SmartTecnoController(modelo, vista);

            // Intercepta el botón de cerrar la ventana (X) para guardar los datos antes de salir
            vista.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    modelo.guardarEstadoVivienda(); // Guarda el estado en estado_vivienda.txt
                    System.exit(0);
                }
            });

            vista.setVisible(true);
        });
    }
}