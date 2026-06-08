package estructurales.composite;

import java.util.List;

/**
 * Componente base para el patron Composite
 * PATRON: Composite - Component
 */
public interface CatalogoComponent {
    String obtenerNombre();
    void mostrar(int indentacion);
    void agregar(CatalogoComponent componente);
    void eliminar(CatalogoComponent componente);
    CatalogoComponent obtenerHijo(int indice);
    List<CatalogoComponent> obtenerHijos();
    boolean esCompuesto();
}