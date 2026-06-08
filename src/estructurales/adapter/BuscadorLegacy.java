package estructurales.adapter;

import java.util.*;
import creacionales.factorymethod.Recurso;
import creacionales.factorymethod.LibroFisico;

/**
 * Sistema legacy de busqueda (interfaz incompatible)
 * PATRON: Adapter - Adaptee
 */
public class BuscadorLegacy {
    
    private Map<String, Recurso> catalogoPorISBN;
    
    public BuscadorLegacy() {
        catalogoPorISBN = new HashMap<>();
        catalogoPorISBN.put("978-3-16-148410-0", new LibroFisico("Clean Code", "Robert Martin"));
        catalogoPorISBN.put("978-0-13-235088-4", new LibroFisico("The Pragmatic Programmer", "David Thomas"));
        catalogoPorISBN.put("978-0-201-63361-0", new LibroFisico("Design Patterns", "Erich Gamma"));
    }
    
    public Recurso buscarPorISBN(String isbn) {
        System.out.println("  [BuscadorLegacy] Buscando por ISBN: " + isbn);
        return catalogoPorISBN.get(isbn);
    }
    
    public Recurso buscarPorCodigoCatalogo(String codigo) {
        System.out.println("  [BuscadorLegacy] Buscando por codigo: " + codigo);
        return catalogoPorISBN.values().stream().findFirst().orElse(null);
    }
}