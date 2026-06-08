package creacionales.factorymethod;

/**
 * Producto concreto: Audiolibro
 */
public class Audiolibro implements Recurso {
    private String titulo;
    private String autor;
    private int duracionMin;
    
    public Audiolibro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.duracionMin = (int)(Math.random() * 300) + 30;
    }
    
    @Override
    public String getTitulo() { return titulo; }
    
    @Override
    public String getAutor() { return autor; }
    
    public int getDuracionMin() { return duracionMin; }
    
    @Override
    public void mostrarInfo() {
        System.out.println("AUDIOLIBRO: " + titulo + " | Autor: " + autor + " | Duracion: " + duracionMin + " min");
    }
}