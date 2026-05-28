package modelo;

public abstract class Actuador implements IDispositivo {
    private final String id;
    private final String nombre;
    protected String estado;

    public Actuador(String id, String nombre, String estadoInicial) {
        this.id = id;
        this.nombre = nombre;
        this.estado = estadoInicial;
    }

    @Override
    public String getID() { return id; }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public String getEstadoActual() { return estado; }

    public abstract void ejecutarAccion(String accion); // Método polimórfico abstracto

    public abstract String[] getAccionesPosibles(); // Devuelve las acciones válidas
}