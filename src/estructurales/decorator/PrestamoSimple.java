package estructurales.decorator;

import creacionales.builder.Prestamo;

/**
 * Prestamo base (sin decoradores)
 * PATRON: Decorator - ConcreteComponent
 */
public class PrestamoSimple implements PrestamoBase {
    
    private Prestamo prestamo;
    private static final double COSTO_BASE = 5.0;
    private static final int TIEMPO_BASE = 10;
    
    public PrestamoSimple(Prestamo prestamo) {
        this.prestamo = prestamo;
    }
    
    @Override
    public String realizar() {
        return "Realizando prestamo basico de: " + prestamo.getRecurso().getTitulo();
    }
    
    @Override
    public double obtenerCosto() {
        return COSTO_BASE;
    }
    
    @Override
    public String obtenerDescripcion() {
        return "Prestamo base (costo: S/ " + COSTO_BASE + ")";
    }
    
    @Override
    public int obtenerTiempoEstimado() {
        return TIEMPO_BASE;
    }
    
    public Prestamo getPrestamo() {
        return prestamo;
    }
}