package modelo;

import java.util.Random;

public class SensorLuz extends Sensor {
    public SensorLuz(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public void actualizarValor() {
        // Simula luxes ambientales entre 0 y 1000
        this.ultimoValor = new Random().nextInt(1001);
    }

    @Override
    public String getEstadoActual() {
        return String.format("%.0f Lux", getValor());
    }
}