package creacionales.factorymethod;

/**
 * Producto concreto: Revista
 */
public class Revista implements Recurso {
    private String titulo;
    private String autor;
    private int edicion;
    
    public Revista(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.edicion = (int)(Math.random() * 100) + 1;
    }
    
    @Override
    public String getTitulo() { return titulo; }
    
    @Override
    public String getAutor() { return autor; }
    
    public int getEdicion() { return edicion; }
    
    @Override
    public void mostrarInfo() {
        System.out.println("REVISTA: " + titulo + " | Autor: " + autor + " | Edicion: " + edicion);
    }
}