package estructurales.decorator;

/**
 * Decorador concreto: agrega seguro al prestamo
 */
public class SeguroDecorator extends PrestamoDecorator {
    
    private String cobertura;
    private double costoAnual;
    
    public SeguroDecorator(PrestamoBase wrapped, String cobertura) {
        super(wrapped);
        this.cobertura = cobertura;
        this.costoAnual = 15.0;
    }
    
    @Override
    public String realizar() {
        return wrapped.realizar() + " + Seguro contratado";
    }
    
    @Override
    public double obtenerCosto() {
        return wrapped.obtenerCosto() + costoAnual;
    }
    
    @Override
    public String obtenerDescripcion() {
        return wrapped.obtenerDescripcion() + " + Seguro: " + cobertura + " (S/ " + costoAnual + ")";
    }
    
    @Override
    public int obtenerTiempoEstimado() {
        return wrapped.obtenerTiempoEstimado() + 3;
    }
}