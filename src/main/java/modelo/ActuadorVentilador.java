package modelo;

public class ActuadorVentilador extends Actuador {
    public ActuadorVentilador(String id, String nombre) {
        super(id, nombre, "OFF");
    }

    @Override
    public void ejecutarAccion(String accion) {
        if (accion.equals("ON") || accion.equals("OFF") || accion.equals("HIGH")) {
            this.estado = accion;
            // Registrar en el log de manera automática
            LoggerService.getInstancia().registrarAccion(getID(), accion);
        }
    }

    @Override
    public String[] getAccionesPosibles() {
        return new String[]{"ON", "OFF", "HIGH"};
    }
}