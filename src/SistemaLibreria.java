import creacionales.factorymethod.*;
import Creacionales.singleton.GestorPrestamos;
import creacionales.builder.*;
import estructurales.adapter.*;
import estructurales.composite.*;
import estructurales.decorator.*;
import java.util.List;

/**
 * Clase principal que integra todos los patrones
 * Demuestra las 7 funciones basicas de la biblioteca
 */
public class SistemaLibreria {
    
    public static void main(String[] args) {
        System.out.println("===========================================================================");
        System.out.println("SISTEMA DE BIBLIOTECA - PATRONES DE DISENO");
        System.out.println("===========================================================================\n");
        
        // ========== 1. FACTORY METHOD - Registrar recurso ==========
        System.out.println("\n[FUNCION 1] Registrar Recurso (Factory Method)");
        System.out.println("-----------------------------------------------------------");
        
        RecursoFactory libroFisicoFactory = new LibroFisicoFactory();
        RecursoFactory libroDigitalFactory = new LibroDigitalFactory();
        RecursoFactory revistaFactory = new RevistaFactory();
        RecursoFactory audiolibroFactory = new AudiolibroFactory();
        
        Recurso libro1 = libroFisicoFactory.crearRecurso("Clean Code", "Robert Martin");
        Recurso libro2 = libroDigitalFactory.crearRecurso("Design Patterns", "Erich Gamma");
        Recurso revista1 = revistaFactory.crearRecurso("National Geographic", "Varios");
        Recurso audiolibro1 = audiolibroFactory.crearRecurso("El Principito", "Antoine Saint-Exupery");
        
        libro1.mostrarInfo();
        libro2.mostrarInfo();
        revista1.mostrarInfo();
        audiolibro1.mostrarInfo();
        
        // ========== 2. SINGLETON - Gestor de prestamos ==========
        System.out.println("\n[FUNCION 2] Gestor de Prestamos (Singleton)");
        System.out.println("-----------------------------------------------------------");
        
        GestorPrestamos gestor = GestorPrestamos.getInstance();
        GestorPrestamos gestor2 = GestorPrestamos.getInstance();
        
        System.out.println("Misma instancia? " + (gestor == gestor2));
        System.out.println("Total prestamos activos: " + gestor.obtenerTotalPrestamosActivos());
        
        // ========== 3. BUILDER - Construir prestamo ==========
        System.out.println("\n[FUNCION 3] Realizar Prestamo (Builder)");
        System.out.println("-----------------------------------------------------------");
        
        Prestamo.Builder builder = new Prestamo.Builder();
        DirectorPrestamos director = new DirectorPrestamos(builder);
        
        Prestamo prestamo1 = director.construirPrestamoBasico("Juan Perez", libro1);
        Prestamo prestamo2 = director.construirPrestamoConMulta("Maria Gomez", revista1, 10.0);
        
        prestamo1.mostrarInfo();
        prestamo2.mostrarInfo();
        
        gestor.registrarPrestamo(prestamo1);
        gestor.registrarPrestamo(prestamo2);
        
        // ========== 4. ADAPTER - Buscar recurso ==========
        System.out.println("\n[FUNCION 4] Buscar Recurso (Adapter)");
        System.out.println("-----------------------------------------------------------");
        
        BuscadorLegacy legacy = new BuscadorLegacy();
        BuscadorRecurso buscador = new AdaptadorBuscador(legacy);
        
        List<Recurso> resultados = buscador.buscarPorTitulo("Clean Code");
        System.out.println("Resultados encontrados: " + resultados.size());
        for (Recurso r : resultados) {
            r.mostrarInfo();
        }
        
        // ========== 5. COMPOSITE - Catalogo jerarquico ==========
        System.out.println("\n[FUNCION 5] Mostrar Catalogo (Composite)");
        System.out.println("-----------------------------------------------------------");
        
        CategoriaComposite raiz = new CategoriaComposite("Biblioteca Central");
        CategoriaComposite ciencia = new CategoriaComposite("Ciencia y Tecnologia");
        CategoriaComposite literatura = new CategoriaComposite("Literatura");
        
        ciencia.agregar(new RecursoHoja(libro1));
        ciencia.agregar(new RecursoHoja(libro2));
        literatura.agregar(new RecursoHoja(revista1));
        literatura.agregar(new RecursoHoja(audiolibro1));
        
        raiz.agregar(ciencia);
        raiz.agregar(literatura);
        
        raiz.mostrar(0);
        
        // ========== 6. DECORATOR - Funcionalidades extra ==========
        System.out.println("\n[FUNCION 6] Funcionalidades Extra (Decorator)");
        System.out.println("-----------------------------------------------------------");
        
        PrestamoBase prestamoBase = new PrestamoSimple(prestamo1);
        System.out.println("Base: " + prestamoBase.obtenerDescripcion());
        System.out.println("Costo total: S/ " + prestamoBase.obtenerCosto());
        
        PrestamoBase prestamoConNotificacion = new NotificacionDecorator(prestamoBase, "juan@email.com");
        System.out.println("\nCon Notificacion: " + prestamoConNotificacion.obtenerDescripcion());
        System.out.println("Costo total: S/ " + prestamoConNotificacion.obtenerCosto());
        
        PrestamoBase prestamoCompleto = new MultaExtraDecorator(prestamoConNotificacion, 5.0, "Devolucion tardia");
        System.out.println("\nCompleto: " + prestamoCompleto.obtenerDescripcion());
        System.out.println("Costo total: S/ " + prestamoCompleto.obtenerCosto());
        
        // ========== 7. Reporte final ==========
        System.out.println("\n[FUNCION 7] Reporte de Prestamos Activos");
        System.out.println("-----------------------------------------------------------");
        System.out.println("Total prestamos activos: " + gestor.obtenerTotalPrestamosActivos());
        
        System.out.println("\n===========================================================================");
        System.out.println("DEMOSTRACION COMPLETADA - 6 PATRONES IMPLEMENTADOS");
        System.out.println("===========================================================================");
    }
}