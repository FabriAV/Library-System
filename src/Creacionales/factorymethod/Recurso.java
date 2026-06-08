package creacionales.factorymethod;

/**
 * Interfaz base para todos los recursos de la biblioteca
 * PATRON: Factory Method - Producto
 */
public interface Recurso {
    String getTitulo();
    String getAutor();
    void mostrarInfo();
}