package modelo;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class SmartTecnoHouse {
    // Instancia única (Patrón Singleton)
    private static SmartTecnoHouse instancia;

    private final List<Sensor> sensores;
    private final List<Actuador> actuadores;

    // Lista de reglas
    private final List<Regla> reglasActivas = new ArrayList<>();

    private static final String ARCHIVO_PERSISTENCIA = "estado_vivienda.txt";

    // Constructor privado para impedir instanciación externa
    private SmartTecnoHouse() {
        this.sensores = new ArrayList<>();
        this.actuadores = new ArrayList<>();
        inicializarDispositivos();

        // Carga los estados anteriores del disco al instanciar el Singleton
        cargarEstadoVivienda();
    }

    // Método de acceso global a la instancia única
    public static SmartTecnoHouse getInstancia() {
        if (instancia == null) {
            instancia = new SmartTecnoHouse();
        }
        return instancia;
    }

    /**
     * Carga el catálogo mínimo exigido más tus ampliaciones.
     */
    private void inicializarDispositivos() {
        // 1. Sensores base obligatorios
        sensores.add(new SensorTemperatura("temp_01", "Sensor Temperatura Salón"));
        sensores.add(new SensorLuz("light_01", "Sensor Luminosidad Terraza"));
        sensores.add(new SensorPresencia("pir_01", "Sensor Presencia Pasillo"));
        // Ampliación: Nuevo Sensor
        sensores.add(new SensorHumedad("hum_01", "Sensor Humedad Cocina"));

        // 2. Actuadores base obligatorios
        actuadores.add(new ActuadorBombilla("bulb_01", "Bombilla Principal Salón"));
        actuadores.add(new ActuadorVentilador("fan_01", "Ventilador Techo Dormitorio"));
        // Ampliación: Nuevo Actuador
        actuadores.add(new ActuadorPersiana("blind_01", "Persiana Motorizada Salón"));

        // 2. Estrategias inyectadas
        reglasActivas.add(new ReglaVentilacionConfortable());
        reglasActivas.add(new ReglaIluminacionAutomatica());
    }

    /**
     * Provoca que todos los sensores del sistema actualicen su valor simulado.
     */
    public void actualizarEstadoSensores() {
        for (Sensor s : sensores) {
            s.actualizarValor(); // Polimorfismo en acción
        }
    }

    public void evaluarReglasDeNegocio() {
        for (Regla r : reglasActivas) {
            r.aplicar(sensores, actuadores); // Polimorfismo en acción (Pattern Strategy)
        }
    }

    /**
     * Guarda el estado actual de todos los actuadores en un archivo de texto plano.
     */
    public void guardarEstadoVivienda() {
        try (FileWriter fw = new FileWriter(ARCHIVO_PERSISTENCIA, false);
             PrintWriter pw = new PrintWriter(fw)) {

            for (Actuador a : actuadores) {
                // Guarda en formato ID=ESTADO (ej: bulb_01=ON)
                pw.println(a.getID() + "=" + a.getEstadoActual());
            }
            System.out.println("Estado de la vivienda guardado correctamente.");
        } catch (IOException e) {
            System.err.println("Error al guardar persistencia: " + e.getMessage());
        }
    }

    /**
     * Carga el estado previo de los actuadores si el archivo existe.
     */
    public void cargarEstadoVivienda() {
        java.io.File archivo = new java.io.File(ARCHIVO_PERSISTENCIA);
        if (!archivo.exists()) {
            System.out.println("No se encontró archivo de persistencia previo. Usando estados por defecto.");
            return;
        }

        try (java.util.Scanner scanner = new java.util.Scanner(archivo)) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                String[] partes = linea.split("=");
                if (partes.length == 2) {
                    String id = partes[0];
                    String estadoGuardado = partes[1];

                    // Buscar el actuador correspondiente y restaurar su estado interno
                    for (Actuador a : actuadores) {
                        if (a.getID().equals(id)) {
                            a.estado = estadoGuardado;
                            break;
                        }
                    }
                }
            }
            System.out.println("Estado de la vivienda restaurado con éxito desde el fichero.");
        } catch (IOException e) {
            System.err.println("Error al cargar la persistencia: " + e.getMessage());
        }
    }

    // Getters encapsulados para las colecciones homogéneas
    public List<Sensor> getSensores() { return sensores; }
    public List<Actuador> getActuadores() { return actuadores; }
}