package creacionales.builder;

import java.util.Date;
import creacionales.factorymethod.Recurso;

/**
 * Clase compleja que se construira con Builder
 * PATRON: Builder - Producto
 */
public class Prestamo {
    private String id;
    private String usuario;
    private Recurso recurso;
    private Date fechaInicio;
    private Date fechaFin;
    private double multa;
    private int renovaciones;
    
    private Prestamo() {}
    
    // Getters
    public String getId() { return id; }
    public String getUsuario() { return usuario; }
    public Recurso getRecurso() { return recurso; }
    public Date getFechaInicio() { return fechaInicio; }
    public Date getFechaFin() { return fechaFin; }
    public double getMulta() { return multa; }
    public int getRenovaciones() { return renovaciones; }
    
    // Setters (package-private)
    void setId(String id) { this.id = id; }
    void setUsuario(String usuario) { this.usuario = usuario; }
    void setRecurso(Recurso recurso) { this.recurso = recurso; }
    void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
    void setMulta(double multa) { this.multa = multa; }
    void setRenovaciones(int renovaciones) { this.renovaciones = renovaciones; }
    
    public void mostrarInfo() {
        System.out.println("+---------------------------------------------------+");
        System.out.println("| ID Prestamo: " + id);
        System.out.println("| Usuario: " + usuario);
        System.out.println("| Recurso: " + recurso.getTitulo());
        System.out.println("| Fecha Inicio: " + fechaInicio);
        System.out.println("| Fecha Fin: " + fechaFin);
        System.out.println("| Multa: S/ " + multa);
        System.out.println("| Renovaciones: " + renovaciones);
        System.out.println("+---------------------------------------------------+");
    }
    
    // ========== BUILDER INTERNO ==========
    public static class Builder implements PrestamoBuilder {
        private final Prestamo prestamo;   // ← Ahora es FINAL, warning solucionado
        
        public Builder() {
            this.prestamo = new Prestamo();
        }
        
        @Override
        public Builder setUsuario(String usuario) {
            prestamo.setUsuario(usuario);
            return this;
        }
        
        @Override
        public Builder setRecurso(Recurso recurso) {
            prestamo.setRecurso(recurso);
            return this;
        }
        
        @Override
        public Builder setFechaInicio(Date fecha) {
            prestamo.setFechaInicio(fecha);
            return this;
        }
        
        @Override
        public Builder setFechaFin(Date fecha) {
            prestamo.setFechaFin(fecha);
            return this;
        }
        
        @Override
        public Builder setMulta(double multa) {
            prestamo.setMulta(multa);
            return this;
        }
        
        @Override
        public Builder setRenovaciones(int num) {
            prestamo.setRenovaciones(num);
            return this;
        }
        
        @Override
        public Prestamo build() {
            prestamo.setId("PREST-" + System.currentTimeMillis());
            if (prestamo.getUsuario() == null || prestamo.getRecurso() == null) {
                throw new IllegalStateException("Usuario y Recurso son obligatorios");
            }
            return prestamo;
        }
    }
}