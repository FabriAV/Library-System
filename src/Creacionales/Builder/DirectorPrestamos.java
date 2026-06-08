package creacionales.builder;

import java.util.Calendar;
import java.util.Date;
import creacionales.factorymethod.Recurso;

/**
 * Director que orquesta la construccion de prestamos
 * PATRON: Builder - Director
 */
public class DirectorPrestamos {
    
    private PrestamoBuilder builder;
    
    public DirectorPrestamos(PrestamoBuilder builder) {
        this.builder = builder;
    }
    
    public void cambiarBuilder(PrestamoBuilder builder) {
        this.builder = builder;
    }
    
    public Prestamo construirPrestamoBasico(String usuario, Recurso recurso) {
        Calendar cal = Calendar.getInstance();
        Date inicio = new Date();
        cal.setTime(inicio);
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fin = cal.getTime();
        
        return builder.setUsuario(usuario)
                .setRecurso(recurso)
                .setFechaInicio(inicio)
                .setFechaFin(fin)
                .setMulta(0)
                .setRenovaciones(0)
                .build();
    }
    
    public Prestamo construirPrestamoLargo(String usuario, Recurso recurso) {
        Calendar cal = Calendar.getInstance();
        Date inicio = new Date();
        cal.setTime(inicio);
        cal.add(Calendar.DAY_OF_MONTH, 30);
        Date fin = cal.getTime();
        
        return builder.setUsuario(usuario)
                .setRecurso(recurso)
                .setFechaInicio(inicio)
                .setFechaFin(fin)
                .setMulta(0)
                .setRenovaciones(0)
                .build();
    }
    
    public Prestamo construirPrestamoConMulta(String usuario, Recurso recurso, double multa) {
        Calendar cal = Calendar.getInstance();
        Date inicio = new Date();
        cal.setTime(inicio);
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fin = cal.getTime();
        
        return builder.setUsuario(usuario)
                .setRecurso(recurso)
                .setFechaInicio(inicio)
                .setFechaFin(fin)
                .setMulta(multa)
                .setRenovaciones(0)
                .build();
    }
}