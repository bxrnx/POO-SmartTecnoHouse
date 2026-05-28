package modelo;

public abstract class Sensor implements IDispositivo {
    private final String id;
    private final String nombre;
    protected double ultimoValor;

    public Sensor(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.ultimoValor = 0.0;
    }

    @Override
    public String getID() { return id; }

    @Override
    public String getNombre() { return nombre; }

    public double getValor() { return ultimoValor; } // Devuelve la última lectura

    public abstract void actualizarValor(); // Método polimórfico abstracto
}