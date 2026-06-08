package creacionales.builder;

import java.util.Date;
import creacionales.factorymethod.Recurso;

/**
 * Interfaz Builder para construir Prestamos
 * PATRON: Builder - Builder Interface
 */
public interface PrestamoBuilder {
    PrestamoBuilder setUsuario(String usuario);
    PrestamoBuilder setRecurso(Recurso recurso);
    PrestamoBuilder setFechaInicio(Date fecha);
    PrestamoBuilder setFechaFin(Date fecha);
    PrestamoBuilder setMulta(double multa);
    PrestamoBuilder setRenovaciones(int num);
    Prestamo build();
}