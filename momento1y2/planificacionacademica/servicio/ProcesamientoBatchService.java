package momento1y2.planificacionacademica.servicio;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import momento1y2.planificacionacademica.estructuras.GestorColaProcesamiento;
import momento1y2.planificacionacademica.modelo.SolicitudInscripcion;
import momento1y2.planificacionacademica.excepciones.ArchivoInvalidoException;
import momento1y2.planificacionacademica.excepciones.EstudianteNoEncontradoException;
import momento1y2.planificacionacademica.excepciones.PreRequisitoNoAprobadoException;

public class ProcesamientoBatchService {

    private GestorColaProcesamiento gestorCola;

    public ProcesamientoBatchService() {
        gestorCola = new GestorColaProcesamiento();
    }

    // Lee el archivo CSV y agrega las solicitudes a la cola
    public void cargarArchivoCSV(String ruta)
            throws ArchivoInvalidoException {

        if (ruta == null || ruta.isBlank()) {
            throw new ArchivoInvalidoException(
                "La ruta del archivo no puede estar vacía."
            );
        }

        int lineaActual = 0;

        try (BufferedReader lector = Files.newBufferedReader(
                Path.of(ruta), StandardCharsets.UTF_8)) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                lineaActual++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] datos = linea.split(",", -1);

                if (datos.length != 2 ||
                    datos[0].trim().isEmpty() ||
                    datos[1].trim().isEmpty()) {

                    throw new ArchivoInvalidoException(
                        "Formato incorrecto en la línea " + lineaActual
                    );
                }

                SolicitudInscripcion solicitud =
                    new SolicitudInscripcion(
                        datos[0].trim(),
                        datos[1].trim()
                    );

                gestorCola.agregarSolicitud(solicitud);
            }

            if (lineaActual == 0) {
                throw new ArchivoInvalidoException(
                    "El archivo está vacío."
                );
            }

            if (gestorCola.estaVacia()) {
                throw new ArchivoInvalidoException(
                    "El archivo no contiene solicitudes válidas."
                );
            }

            System.out.println(
                "Solicitudes cargadas: "
                + gestorCola.cantidadSolicitudes()
            );

        } catch (ArchivoInvalidoException e) {
            throw e;

        } catch (IOException | IllegalArgumentException e) {
            throw new ArchivoInvalidoException(
                "No se pudo leer el archivo: " + e.getMessage()
            );
        }
    }

    // Procesa las solicitudes en orden FIFO
    public void procesarSolicitudes(InscripcionService servicio) {

        if (servicio == null) {
            throw new IllegalArgumentException(
                "El servicio de inscripciones no puede ser nulo."
            );
        }

        int exitosas = 0;
        int fallidas = 0;
        int numero = 0;

        System.out.println("\n===== PROCESAMIENTO BATCH =====");

        while (!gestorCola.estaVacia()) {

            SolicitudInscripcion solicitud =
                gestorCola.atenderSolicitud();

            numero++;

            try {

                boolean resultado = servicio.inscribirEstudiante(
                    solicitud.getIdEstudiante(),
                    solicitud.getCodigoMateria()
                );

                if (resultado) {

                    exitosas++;

                    System.out.println(
                        "[" + numero + "] "
                        + solicitud.getIdEstudiante()
                        + " -> "
                        + solicitud.getCodigoMateria()
                        + " -> Exitosa"
                    );

                } else {

                    fallidas++;

                    System.out.println(
                        "[" + numero + "] "
                        + solicitud.getIdEstudiante()
                        + " -> "
                        + solicitud.getCodigoMateria()
                        + " -> Fallida: solicitud no realizada."
                    );
                }

            } catch (EstudianteNoEncontradoException |
                     PreRequisitoNoAprobadoException e) {

                fallidas++;

                System.out.println(
                    "[" + numero + "] "
                    + solicitud.getIdEstudiante()
                    + " -> "
                    + solicitud.getCodigoMateria()
                    + " -> Fallida: "
                    + e.getMessage()
                );
            }
        }

        System.out.println("\n===== RESUMEN FINAL =====");
        System.out.println("Inscripciones exitosas: " + exitosas);
        System.out.println("Inscripciones fallidas: " + fallidas);
        System.out.println("Total procesadas: " + numero);
    }

    public int cantidadPendiente() {
        return gestorCola.cantidadSolicitudes();
    }
}