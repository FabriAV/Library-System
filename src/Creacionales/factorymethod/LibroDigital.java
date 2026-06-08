package creacionales.factorymethod;

/**
 * Producto concreto: Libro Digital
 */
public class LibroDigital implements Recurso {
    private String titulo;
    private String autor;
    private double tamanioMB;
    
    public LibroDigital(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.tamanioMB = (double)Math.round((Math.random() * 10 + 1) * 10) / 10;
    }
    
    @Override
    public String getTitulo() { return titulo; }
    
    @Override
    public String getAutor() { return autor; }
    
    public double getTamanioMB() { return tamanioMB; }
    
    @Override
    public void mostrarInfo() {
        System.out.println("LIBRO DIGITAL: " + titulo + " | Autor: " + autor + " | Tamano: " + tamanioMB + " MB");
    }
}