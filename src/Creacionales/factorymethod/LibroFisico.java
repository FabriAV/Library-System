package creacionales.factorymethod;

/**
 * Producto concreto: Libro Fisico
 */
public class LibroFisico implements Recurso {
    private String titulo;
    private String autor;
    private int numPaginas;
    
    public LibroFisico(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = (int)(Math.random() * 500) + 50;
    }
    
    @Override
    public String getTitulo() { return titulo; }
    
    @Override
    public String getAutor() { return autor; }
    
    public int getNumPaginas() { return numPaginas; }
    
    @Override
    public void mostrarInfo() {
        System.out.println("LIBRO FISICO: " + titulo + " | Autor: " + autor + " | Paginas: " + numPaginas);
    }
}