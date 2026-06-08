package estructurales.composite;

import java.util.ArrayList;
import java.util.List;
import creacionales.factorymethod.Recurso;

/**
 * Hoja del Composite: representa un recurso individual
 * PATRON: Composite - Leaf
 */
public class RecursoHoja implements CatalogoComponent {
    
    private Recurso recurso;
    
    public RecursoHoja(Recurso recurso) {
        this.recurso = recurso;
    }
    
    @Override
    public String obtenerNombre() {
        return recurso.getTitulo();
    }
    
    @Override
    public void mostrar(int indentacion) {
        String indent = "  ".repeat(indentacion);
        System.out.print(indent + "> ");
        recurso.mostrarInfo();
    }
    
    @Override
    public void agregar(CatalogoComponent componente) {
        throw new UnsupportedOperationException("No se puede agregar a una hoja");
    }
    
    @Override
    public void eliminar(CatalogoComponent componente) {
        throw new UnsupportedOperationException("No se puede eliminar de una hoja");
    }
    
    @Override
    public CatalogoComponent obtenerHijo(int indice) {
        throw new UnsupportedOperationException("Una hoja no tiene hijos");
    }
    
    @Override
    public List<CatalogoComponent> obtenerHijos() {
        return new ArrayList<>();
    }
    
    @Override
    public boolean esCompuesto() {
        return false;
    }
    
    public Recurso getRecurso() {
        return recurso;
    }
}