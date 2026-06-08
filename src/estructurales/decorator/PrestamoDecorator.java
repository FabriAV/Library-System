package estructurales.decorator;

/**
 * Decorador abstracto
 * PATRON: Decorator - Decorator
 */
public abstract class PrestamoDecorator implements PrestamoBase {
    
    protected PrestamoBase wrapped;
    
    public PrestamoDecorator(PrestamoBase wrapped) {
        this.wrapped = wrapped;
    }
    
    @Override
    public String realizar() {
        return wrapped.realizar();
    }
    
    @Override
    public double obtenerCosto() {
        return wrapped.obtenerCosto();
    }
    
    @Override
    public String obtenerDescripcion() {
        return wrapped.obtenerDescripcion();
    }
    
    @Override
    public int obtenerTiempoEstimado() {
        return wrapped.obtenerTiempoEstimado();
    }
}