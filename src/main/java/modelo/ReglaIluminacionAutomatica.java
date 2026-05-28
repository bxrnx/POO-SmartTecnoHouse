package modelo;

import java.util.List;

public class ReglaIluminacionAutomatica implements Regla {
    @Override
    public void aplicar(List<Sensor> sensores, List<Actuador> actuadores) {
        double luxes = 1000.0;
        for (Sensor s : sensores) {
            if (s.getID().equals("light_01")) {
                luxes = s.getValor();
                break;
            }
        }
        for (Actuador a : actuadores) {
            if (a.getID().equals("bulb_01")) {
                if (luxes < 200.0) a.ejecutarAccion("ON");
                else a.ejecutarAccion("OFF");
                break;
            }
        }
    }

    @Override
    public String getNombreRegla() {
        return "R2. Iluminación (Luz < 200 Lux -> Bombilla ON)";
    }
}