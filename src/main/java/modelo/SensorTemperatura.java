package modelo;

import java.util.Random;

public class SensorTemperatura extends Sensor {
    public SensorTemperatura(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public void actualizarValor() {
        // Simula una temperatura variable entre 15°C y 30°C
        this.ultimoValor = 15.0 + (30.0 - 15.0) * new Random().nextDouble();
    }

    @Override
    public String getEstadoActual() {
        return String.format("%.1f °C", getValor());
    }
}