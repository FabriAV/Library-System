package creacionales.factorymethod;

/**
 * Factory concreto para crear Audiolibros
 */
public class AudiolibroFactory extends RecursoFactory {
    @Override
    public Recurso crearRecurso(String titulo, String autor) {
        return new Audiolibro(titulo, autor);
    }
}