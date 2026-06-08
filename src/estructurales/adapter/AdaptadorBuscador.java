package estructurales.adapter;

import java.util.*;
import creacionales.factorymethod.Recurso;

/**
 * Adaptador que convierte BuscadorLegacy a la interfaz BuscadorRecurso
 * PATRON: Adapter - Adapter
 */
public class AdaptadorBuscador implements BuscadorRecurso {
    
    private final BuscadorLegacy legacy;           // ← Añade FINAL
    private final Map<String, String> mapaTituloISBN;   // ← Añade FINAL
    
    public AdaptadorBuscador(BuscadorLegacy legacy) {
        this.legacy = legacy;
        this.mapaTituloISBN = new HashMap<>();
        
        mapaTituloISBN.put("Clean Code", "978-3-16-148410-0");
        mapaTituloISBN.put("The Pragmatic Programmer", "978-0-13-235088-4");
        mapaTituloISBN.put("Design Patterns", "978-0-201-63361-0");
    }
    
    @Override
    public List<Recurso> buscarPorTitulo(String titulo) {
        System.out.println("  [Adaptador] Recibida busqueda por titulo: " + titulo);
        
        String isbn = mapaTituloISBN.get(titulo);
        
        if (isbn != null) {
            Recurso recurso = legacy.buscarPorISBN(isbn);
            if (recurso != null) {
                return Arrays.asList(recurso);
            }
        }
        
        System.out.println("  [Adaptador] No se encontro el recurso para: " + titulo);
        return new ArrayList<>();
    }
    
    @Override
    public List<Recurso> buscarPorAutor(String autor) {
        System.out.println("  [Adaptador] Buscando por autor: " + autor);
        
        List<Recurso> resultados = new ArrayList<>();
        
        for (String isbn : mapaTituloISBN.values()) {
            Recurso recurso = legacy.buscarPorISBN(isbn);
            if (recurso != null && recurso.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultados.add(recurso);
            }
        }
        
        return resultados;
    }
}