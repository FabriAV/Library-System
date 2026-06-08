package estructurales.decorator;

/**
 * Decorador concreto: agrega multa extra al prestamo
 * PATRON: Decorator - ConcreteDecorator
 */
public class MultaExtraDecorator extends PrestamoDecorator {
    
    private double montoMulta;
    private String razonMulta;
    
    public MultaExtraDecorator(PrestamoBase wrapped, double montoMulta, String razonMulta) {
        super(wrapped);
        this.montoMulta = montoMulta;
        this.razonMulta = razonMulta;
    }
    
    @Override
    public String realizar() {
        String resultado = wrapped.realizar();
        aplicarMulta();
        return resultado + " + Multa aplicada (S/ " + montoMulta + ")";
    }
    
    @Override
    public double obtenerCosto() {
        return wrapped.obtenerCosto() + montoMulta;
    }
    
    @Override
    public String obtenerDescripcion() {
        return wrapped.obtenerDescripcion() + " + Multa extra: " + razonMulta + " (S/ " + montoMulta + ")";
    }
    
    private void aplicarMulta() {
        System.out.println("  [MULTA] Aplicando multa: " + razonMulta);
        System.out.println("  [MULTA] Monto: S/ " + montoMulta);
    }
}