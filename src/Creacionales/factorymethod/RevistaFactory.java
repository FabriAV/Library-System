package creacionales.factorymethod;

/**
 * Factory concreto para crear Revistas
 */
public class RevistaFactory extends RecursoFactory {
    @Override
    public Recurso crearRecurso(String titulo, String autor) {
        return new Revista(titulo, autor);
    }
}