package estructurales.adapter;

import java.util.List;
import creacionales.factorymethod.Recurso;

/**
 * Interfaz esperada por el cliente
 * PATRON: Adapter - Target
 */
public interface BuscadorRecurso {
    List<Recurso> buscarPorTitulo(String titulo);
    List<Recurso> buscarPorAutor(String autor);
}