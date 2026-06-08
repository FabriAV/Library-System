package estructurales.decorator;

import java.time.LocalDateTime;

/**
 * Decorador concreto: agrega notificaciones al prestamo
 * PATRON: Decorator - ConcreteDecorator
 */
public class NotificacionDecorator extends PrestamoDecorator {
    
    private String emailUsuario;
    
    public NotificacionDecorator(PrestamoBase wrapped, String emailUsuario) {
        super(wrapped);
        this.emailUsuario = emailUsuario;
    }
    
    @Override
    public String realizar() {
        String resultado = wrapped.realizar();
        enviarNotificacion();
        return resultado + " + Notificacion enviada";
    }
    
    @Override
    public double obtenerCosto() {
        return wrapped.obtenerCosto() + 2.0;
    }
    
    @Override
    public String obtenerDescripcion() {
        return wrapped.obtenerDescripcion() + " + Notificacion por email (S/ 2.00)";
    }
    
    @Override
    public int obtenerTiempoEstimado() {
        return wrapped.obtenerTiempoEstimado() + 1;
    }
    
    private void enviarNotificacion() {
        System.out.println("  [EMAIL] Enviando notificacion a: " + emailUsuario);
        System.out.println("  [EMAIL] Mensaje: Su prestamo ha sido registrado en " + LocalDateTime.now());
    }
}