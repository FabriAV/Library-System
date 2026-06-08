package estructurales.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite: representa una categoria que puede contener subcategorias o recursos
 * PATRON: Composite - Composite
 */
public class CategoriaComposite implements CatalogoComponent {
    
    private String nombre;
    private List<CatalogoComponent> componentes;
    
    public CategoriaComposite(String nombre) {
        this.nombre = nombre;
        this.componentes = new ArrayList<>();
    }
    
    @Override
    public String obtenerNombre() {
        return nombre;
    }
    
    @Override
    public void mostrar(int indentacion) {
        String indent = "  ".repeat(indentacion);
        System.out.println(indent + "[CARPETA] " + nombre);
        
        for (CatalogoComponent componente : componentes) {
            componente.mostrar(indentacion + 1);
        }
    }
    
    @Override
    public void agregar(CatalogoComponent componente) {
        componentes.add(componente);
        System.out.println("  [OK] Agregado '" + componente.obtenerNombre() + "' a categoria '" + nombre + "'");
    }
    
    @Override
    public void eliminar(CatalogoComponent componente) {
        componentes.remove(componente);
        System.out.println("  [OK] Eliminado '" + componente.obtenerNombre() + "' de categoria '" + nombre + "'");
    }
    
    @Override
    public CatalogoComponent obtenerHijo(int indice) {
        if (indice >= 0 && indice < componentes.size()) {
            return componentes.get(indice);
        }
        return null;
    }
    
    @Override
    public List<CatalogoComponent> obtenerHijos() {
        return new ArrayList<>(componentes);
    }
    
    @Override
    public boolean esCompuesto() {
        return true;
    }
}