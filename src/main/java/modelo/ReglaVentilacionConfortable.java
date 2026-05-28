package modelo;

import java.util.List;

public class ReglaVentilacionConfortable implements Regla {
    @Override
    public void aplicar(List<Sensor> sensores, List<Actuador> actuadores) {
        double temp = 0.0;
        for (Sensor s : sensores) {
            if (s.getID().equals("temp_01")) {
                temp = s.getValor();
                break;
            }
        }
        for (Actuador a : actuadores) {
            if (a.getID().equals("fan_01")) {
                if (temp > 24.0) a.ejecutarAccion("ON");
                else a.ejecutarAccion("OFF");
                break;
            }
        }
    }

    @Override
    public String getNombreRegla() {
        return "R1. Ventilación (Temp > 24°C -> Ventilador ON)";
    }
}