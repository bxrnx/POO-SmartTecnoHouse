package modelo;

public class ActuadorPersiana extends Actuador {
    public ActuadorPersiana(String id, String nombre) {
        super(id, nombre, "PARADA");
    }

    @Override
    public void ejecutarAccion(String accion) {
        if (accion.equals("SUBIR") || accion.equals("BAJAR") || accion.equals("PARAR")) {
            this.estado = accion;
            // Registrar en el log de manera automática
            LoggerService.getInstancia().registrarAccion(getID(), accion);
        }
    }

    @Override
    public String[] getAccionesPosibles() {
        return new String[]{"SUBIR", "BAJAR", "PARAR"};
    }
}