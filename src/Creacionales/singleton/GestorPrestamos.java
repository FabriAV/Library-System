package Creacionales.singleton;

import java.util.ArrayList;
import java.util.List;
import creacionales.builder.Prestamo;

/**
 * Gestor de Prestamos implementado como Singleton
 * PATRON: Singleton - Garantiza una unica instancia global
 */
public class GestorPrestamos {
    
    private static volatile GestorPrestamos instancia;
    private List<Prestamo> prestamosActivos;
    private int contadorPrestamos;
    
    private GestorPrestamos() {
        prestamosActivos = new ArrayList<>();
        contadorPrestamos = 0;
        System.out.println("[OK] GestorPrestamos inicializado (Singleton)");
    }
    
    public static GestorPrestamos getInstance() {
        if (instancia == null) {
            synchronized (GestorPrestamos.class) {
                if (instancia == null) {
                    instancia = new GestorPrestamos();
                }
            }
        }
        return instancia;
    }
    
    public void registrarPrestamo(Prestamo prestamo) {
        prestamosActivos.add(prestamo);
        contadorPrestamos++;
        System.out.println("[OK] Prestamo registrado: " + prestamo.getId());
    }
    
    public void eliminarPrestamo(String id) {
        prestamosActivos.removeIf(p -> p.getId().equals(id));
        System.out.println("[OK] Prestamo eliminado: " + id);
    }
    
    public List<Prestamo> obtenerPrestamosActivos() {
        return new ArrayList<>(prestamosActivos);
    }
    
    public int obtenerTotalPrestamosActivos() {
        return prestamosActivos.size();
    }
    
    public Prestamo buscarPrestamo(String id) {
        return prestamosActivos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}