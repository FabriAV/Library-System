package creacionales.factorymethod;

/**
 * Clase abstracta Factory
 * PATRON: Factory Method - Creator
 */
public abstract class RecursoFactory {
    public abstract Recurso crearRecurso(String titulo, String autor);
}