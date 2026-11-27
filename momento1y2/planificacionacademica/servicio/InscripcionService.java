
package momento1y2.planificacionacademica.servicio;

import java.util.LinkedList;

import momento1y2.planificacionacademica.modelo.Estudiante;
import momento1y2.planificacionacademica.modelo.Materia;
import momento1y2.planificacionacademica.modelo.Inscripcion;
import momento1y2.planificacionacademica.modelo.EstadoInscripcion;

import momento1y2.planificacionacademica.estructuras.GestorEstudiantes;
import momento1y2.planificacionacademica.estructuras.GestorMaterias;
import momento1y2.planificacionacademica.estructuras.GestorColaEspera;

import momento1y2.planificacionacademica.excepciones.EstudianteNoEncontradoException;
import momento1y2.planificacionacademica.excepciones.PreRequisitoNoAprobadoException;

public class InscripcionService {

        private GestorEstudiantes gestorEstudiantes;
        private GestorMaterias gestorMaterias;
        private LinkedList<Inscripcion> inscripciones;

        public InscripcionService(
                        GestorEstudiantes gestorEstudiantes,
                        GestorMaterias gestorMaterias) {

                this.gestorEstudiantes = gestorEstudiantes;
                this.gestorMaterias = gestorMaterias;
                this.inscripciones = new LinkedList<>();
        }

        // Inscribir un estudiante en una materia
        public boolean inscribirEstudiante(
                        String idEstudiante,
                        String codigoMateria)
                        throws EstudianteNoEncontradoException,
                        PreRequisitoNoAprobadoException {

                Estudiante estudiante = gestorEstudiantes.buscarEstudiante(idEstudiante);

                if (estudiante == null) {
                        throw new EstudianteNoEncontradoException(
                                        "El estudiante no existe.");
                }

                Materia materia = gestorMaterias.buscarMateria(codigoMateria);

                if (materia == null) {
                        System.out.println("La materia no existe.");
                        return false;
                }

                // Evitar inscripciones duplicadas
                boolean inscripcionActiva = false;

                for (Inscripcion inscripcion : inscripciones) {

                        if (inscripcion.getEstudianteId().equals(idEstudiante)
                                        && inscripcion.getCodigoMateria().equals(codigoMateria)
                                        && (inscripcion.getEstado() == EstadoInscripcion.INSCRITA
                                                        || inscripcion.getEstado() == EstadoInscripcion.EN_ESPERA)) {

                                inscripcionActiva = true;
                                break;
                        }
                }

                if (inscripcionActiva) {
                        System.out.println(
                                        "El estudiante ya tiene una inscripción activa.");
                        return false;
                }

                // Validar prerrequisitos
                for (String prerrequisito : materia.getPrerrequisitos()) {

                        if (!estudiante.getHistorialMaterias().contains(prerrequisito)) {

                                throw new PreRequisitoNoAprobadoException(
                                                "El estudiante no ha aprobado el prerrequisito: "
                                                                + prerrequisito);
                        }
                }

                // Crear la inscripción
                Inscripcion nuevaInscripcion = new Inscripcion(
                                idEstudiante,
                                codigoMateria,
                                estudiante.getSemestre());

                // Conectar el gestor con la cola de la materia
                GestorColaEspera gestorCola = new GestorColaEspera(materia.getColaEspera());

                // Verificar disponibilidad de cupos
                if (materia.getCuposDisponibles() > 0) {

                        materia.getEstudiantesInscritos().add(idEstudiante);

                        nuevaInscripcion.setEstado(EstadoInscripcion.INSCRITA);

                        System.out.println(
                                        "Inscripción realizada correctamente.");

                } else {

                        gestorCola.agregarEstudiante(idEstudiante);

                        nuevaInscripcion.setEstado(EstadoInscripcion.EN_ESPERA);

                        System.out.println(
                                        "No hay cupos disponibles. "
                                                        + "Estudiante agregado a la lista de espera.");
                }

                inscripciones.add(nuevaInscripcion);

                return true;
        }

        // Cancelar una inscripción
        public void cancelarInscripcion(
                        String idEstudiante,
                        String codigoMateria) {

                Materia materia = gestorMaterias.buscarMateria(codigoMateria);

                if (materia == null) {
                        System.out.println("La materia no existe.");
                        return;
                }

                Inscripcion inscripcionEncontrada = null;

                // Buscar la inscripción activa
                for (Inscripcion inscripcion : inscripciones) {

                        if (inscripcion.getEstudianteId().equals(idEstudiante)
                                        && inscripcion.getCodigoMateria().equals(codigoMateria)
                                        && (inscripcion.getEstado() == EstadoInscripcion.INSCRITA
                                                        || inscripcion.getEstado() == EstadoInscripcion.EN_ESPERA)) {

                                inscripcionEncontrada = inscripcion;
                                break;
                        }
                }

                if (inscripcionEncontrada == null) {
                        System.out.println(
                                        "No se encontró una inscripción activa.");
                        return;
                }

                // Si estaba en lista de espera
                if (inscripcionEncontrada.getEstado() == EstadoInscripcion.EN_ESPERA) {

                        GestorColaEspera gestorCola = new GestorColaEspera(materia.getColaEspera());

                        gestorCola.eliminarEstudiante(idEstudiante);

                        inscripcionEncontrada.setEstado(
                                        EstadoInscripcion.CANCELADA);

                        System.out.println(
                                        "Inscripción en lista de espera cancelada.");

                        return;
                }

                // Si estaba inscrito, liberar el cupo
                materia.getEstudiantesInscritos().remove(idEstudiante);

                inscripcionEncontrada.setEstado(
                                EstadoInscripcion.CANCELADA);

                System.out.println("Inscripción cancelada correctamente.");

                // Atender al primer estudiante de la cola
                GestorColaEspera gestorCola = new GestorColaEspera(materia.getColaEspera());

                if (!gestorCola.estaVacia()) {

                        try {

                                String siguienteEstudiante = gestorCola.atenderSiguiente();

                                materia.getEstudiantesInscritos().add(
                                                siguienteEstudiante);

                                // Actualizar el estado de su inscripción
                                for (Inscripcion inscripcion : inscripciones) {

                                        if (inscripcion.getEstudianteId()
                                                        .equals(siguienteEstudiante)
                                                        && inscripcion.getCodigoMateria()
                                                                        .equals(codigoMateria)
                                                        && inscripcion.getEstado() == EstadoInscripcion.EN_ESPERA) {

                                                inscripcion.setEstado(
                                                                EstadoInscripcion.INSCRITA);

                                                break;
                                        }
                                }

                                System.out.println(
                                                "Cupo asignado automáticamente al estudiante: "
                                                                + siguienteEstudiante);

                        } catch (momento1y2.planificacionacademica.excepciones.ColaDeEsperaVaciaException e) {

                                System.out.println(e.getMessage());
                        }
                }
        }

        // Consultar todas las inscripciones
        public LinkedList<Inscripcion> listarInscripciones() {

                return new LinkedList<>(inscripciones);
        }
}
