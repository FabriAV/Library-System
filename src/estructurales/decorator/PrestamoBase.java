package estructurales.decorator;

/**
 * Interfaz base para prestamos
 * PATRON: Decorator - Component
 */
public interface PrestamoBase {
    String realizar();
    double obtenerCosto();
    String obtenerDescripcion();
    int obtenerTiempoEstimado();
}