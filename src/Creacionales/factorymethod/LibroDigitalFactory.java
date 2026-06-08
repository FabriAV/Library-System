package creacionales.factorymethod;

/**
 * Factory concreto para crear Libros Digitales
 */
public class LibroDigitalFactory extends RecursoFactory {
    @Override
    public Recurso crearRecurso(String titulo, String autor) {
        return new LibroDigital(titulo, autor);
    }
}