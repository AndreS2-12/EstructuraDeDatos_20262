
package momento1y2.planificacionacademica.estructuras;

import java.util.LinkedList;
import java.util.Queue;

import momento1y2.planificacionacademica.modelo.SolicitudInscripcion;

public class GestorColaProcesamiento {

    private Queue<SolicitudInscripcion> cola;

    public GestorColaProcesamiento() {
        cola = new LinkedList<>();
    }

    // Agrega una solicitud al final de la cola
    public void agregarSolicitud(SolicitudInscripcion solicitud) {

        if (solicitud == null) {
            throw new IllegalArgumentException(
                "La solicitud no puede ser nula."
            );
        }

        cola.offer(solicitud);

        System.out.println("Solicitud agregada a la cola.");
    }

    // Retira y devuelve la primera solicitud
    public SolicitudInscripcion atenderSolicitud() {

        return cola.poll();
    }

    // Consulta la primera solicitud sin retirarla
    public SolicitudInscripcion consultarSiguiente() {

        return cola.peek();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }

    public int cantidadSolicitudes() {
        return cola.size();
    }
}