package modelo;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerService {
    private static LoggerService instancia;
    private static final String ARCHIVO_LOG = "actuators.log";

    private LoggerService() {}

    public static LoggerService getInstancia() {
        if (instancia == null) {
            instancia = new LoggerService();
        }
        return instancia;
    }

    /**
     * Escribe una línea en actuators.log con la marca de tiempo y la acción ejecutada.
     */
    public void registrarAccion(String idActuador, String accion) {
        try (FileWriter fw = new FileWriter(ARCHIVO_LOG, true);
             PrintWriter pw = new PrintWriter(fw)) {

            String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            pw.println(String.format("[%s] ACTUADOR: %s -> ACCIÓN: %s", fechaHora, idActuador, accion));

        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
    }
}