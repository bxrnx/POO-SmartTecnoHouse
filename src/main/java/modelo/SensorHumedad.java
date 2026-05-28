package modelo;

import java.util.Random;

public class SensorHumedad extends Sensor {
    public SensorHumedad(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public void actualizarValor() {
        // Simula porcentaje de humedad relativa de 30% a 90%
        this.ultimoValor = 30.0 + (90.0 - 30.0) * new Random().nextDouble();
    }

    @Override
    public String getEstadoActual() {
        return String.format("%.1f %% RH", getValor());
    }
}