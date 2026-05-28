package modelo;

import java.util.Random;

public class SensorPresencia extends Sensor {
    public SensorPresencia(String id, String nombre) {
        super(id,nombre);
    }

    @Override
    public void actualizarValor() {
        // 0.0 significa Sin Movimiento, 1.0 significa Movimiento Detectado
        this.ultimoValor = new Random().nextBoolean() ? 1.0 : 0.0;
    }

    @Override
    public String getEstadoActual() {
        return (getValor() == 1.0) ? "MOVIMIENTO" : "VACÍO";
    }
}