
package momento1y2.planificacionacademica.estructuras;

import java.util.Stack;

public class GestorNavegacionReportes {

    private Stack<String> pilaAtras;
    private Stack<String> pilaAdelante;
    private String reporteActual;

    public GestorNavegacionReportes() {
        pilaAtras = new Stack<>();
        pilaAdelante = new Stack<>();
        reporteActual = null;
    }

    // Abrir un nuevo reporte.
    public void abrirReporte(String nuevoReporte) {

        if (nuevoReporte == null || nuevoReporte.isBlank()) {
            throw new IllegalArgumentException(
                "El reporte no puede estar vacío."
            );
        }

        if (reporteActual != null) {
            pilaAtras.push(reporteActual);
        }

        reporteActual = nuevoReporte;

        // Al abrir un reporte nuevo se limpia el historial adelante.
        pilaAdelante.clear();

        System.out.println("Reporte abierto: " + reporteActual);
    }

    // Regresar al reporte anterior.
    public String volverAtras() {

        if (pilaAtras.isEmpty()) {
            System.out.println("No hay reportes anteriores.");
            return null;
        }

        pilaAdelante.push(reporteActual);
        reporteActual = pilaAtras.pop();

        System.out.println("Regresando a: " + reporteActual);

        return reporteActual;
    }

    // Avanzar al siguiente reporte.
    public String volverAdelante() {

        if (pilaAdelante.isEmpty()) {
            System.out.println("No hay reportes siguientes.");
            return null;
        }

        pilaAtras.push(reporteActual);
        reporteActual = pilaAdelante.pop();

        System.out.println("Avanzando a: " + reporteActual);

        return reporteActual;
    }

    public String getReporteActual() {
        return reporteActual;
    }

    public boolean hayReportesAnteriores() {
        return !pilaAtras.isEmpty();
    }

    public boolean hayReportesSiguientes() {
        return !pilaAdelante.isEmpty();
    }
}