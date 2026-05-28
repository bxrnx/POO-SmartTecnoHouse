package modelo;

public interface IDispositivo {
    String getID();           // Devuelve el identificador único
    String getNombre();       // Devuelve el nombre legible
    String getEstadoActual(); // Devuelve el resumen del estado
}