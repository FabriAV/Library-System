package creacionales.factorymethod;

/**
 * Factory concreto para crear Libros Fisicos
 */
public class LibroFisicoFactory extends RecursoFactory {
    @Override
    public Recurso crearRecurso(String titulo, String autor) {
        return new LibroFisico(titulo, autor);
    }
}