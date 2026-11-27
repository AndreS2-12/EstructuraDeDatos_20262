
package momento1y2.planificacionacademica;

import java.util.Scanner;

import momento1y2.planificacionacademica.modelo.Estudiante;
import momento1y2.planificacionacademica.modelo.Materia;
import momento1y2.planificacionacademica.modelo.Aula;

import momento1y2.planificacionacademica.estructuras.GestorEstudiantes;
import momento1y2.planificacionacademica.estructuras.GestorMaterias;
import momento1y2.planificacionacademica.estructuras.GestorDeshacerRehacer;
import momento1y2.planificacionacademica.estructuras.OperacionInscripcion;
import momento1y2.planificacionacademica.estructuras.GestorAulas;
import momento1y2.planificacionacademica.estructuras.GestorHorarios;

import momento1y2.planificacionacademica.servicio.InscripcionService;
import momento1y2.planificacionacademica.servicio.ProcesamientoBatchService;

import momento1y2.planificacionacademica.excepciones.PilaDeshacerVaciaException;
import momento1y2.planificacionacademica.excepciones.PilaRehacerVaciaException;
import momento1y2.planificacionacademica.excepciones.HorarioConflictivoException;
import momento1y2.planificacionacademica.excepciones.EstudianteNoEncontradoException;
import momento1y2.planificacionacademica.excepciones.PreRequisitoNoAprobadoException;
import momento1y2.planificacionacademica.excepciones.ArchivoInvalidoException;

public class Main {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                // ==========================================
                // 1. CREAR LOS GESTORES Y SERVICIOS
                // ==========================================

                GestorEstudiantes gestorEstudiantes = new GestorEstudiantes();

                GestorMaterias gestorMaterias = new GestorMaterias();

                GestorAulas gestorAulas = new GestorAulas();

                GestorHorarios gestorHorarios = new GestorHorarios(gestorAulas);

                InscripcionService servicioInscripcion = new InscripcionService(
                                gestorEstudiantes,
                                gestorMaterias);

                GestorDeshacerRehacer gestorOperaciones = new GestorDeshacerRehacer();

                ProcesamientoBatchService batch = new ProcesamientoBatchService();

                int opcion = 0;

                // ==========================================
                // 2. MENU PRINCIPAL
                // ==========================================

                do {

                        System.out.println("\n==============================================");
                        System.out.println(" PLANIFICACION ACADEMICA - SISTEMA UNIVERSITARIO");
                        System.out.println("==============================================");

                        System.out.println("\n=== GESTION DE ESTUDIANTES ===");
                        System.out.println("1. Registrar estudiante");
                        System.out.println("2. Buscar estudiante por ID");
                        System.out.println("3. Listar todos los estudiantes");
                        System.out.println("4. Eliminar estudiante");

                        System.out.println("\n=== GESTION DE MATERIAS ===");
                        System.out.println("5. Crear materia");
                        System.out.println("6. Agregar prerrequisito");
                        System.out.println("7. Mostrar prerrequisitos");
                        System.out.println("8. Inscribir estudiante");
                        System.out.println("9. Cancelar inscripcion");
                        System.out.println("10. Mostrar cola de espera");

                        System.out.println("\n=== GESTION DE HORARIOS ===");
                        System.out.println("11. Reservar horario en aula");
                        System.out.println("12. Liberar horario");
                        System.out.println("13. Consultar disponibilidad");

                        System.out.println("\n=== RUTAS ENTRE EDIFICIOS ===");
                        System.out.println("14. Agregar conexion entre edificios");
                        System.out.println("15. Calcular ruta mas corta");

                        System.out.println("\n=== REPORTES ACADEMICOS ===");
                        System.out.println("16. Registrar nota");
                        System.out.println("17. Ver reporte academico");
                        System.out.println("18. Navegador de reportes");

                        System.out.println("\n=== SISTEMA DESHACER/REHACER ===");
                        System.out.println("19. Deshacer ultima operacion");
                        System.out.println("20. Rehacer ultima operacion");

                        System.out.println("\n=== PROCESAMIENTO POR LOTES ===");
                        System.out.println("21. Procesar archivo CSV");

                        System.out.println("\n=== SALIR ===");
                        System.out.println("22. Salir");

                        System.out.print("\nSeleccione una opcion: ");

                        if (scanner.hasNextInt()) {
                                opcion = scanner.nextInt();
                                scanner.nextLine();
                        } else {
                                System.out.println("Debe ingresar un numero.");
                                scanner.nextLine();
                                opcion = 0;
                        }

                        // ==========================================
                        // 3. PROCESAR OPCION SELECCIONADA
                        // ==========================================

                        switch (opcion) {

                                // --------------------------------------
                                // 1. REGISTRAR ESTUDIANTE
                                // --------------------------------------

                                case 1:

                                        System.out.println("\n===== REGISTRAR ESTUDIANTE =====");

                                        System.out.print("Nombre: ");
                                        String nombre = scanner.nextLine();

                                        System.out.print("ID: ");
                                        String id = scanner.nextLine();

                                        System.out.print("Email: ");
                                        String email = scanner.nextLine();

                                        System.out.print("Semestre actual: ");
                                        int semestre = scanner.nextInt();
                                        scanner.nextLine();

                                        Estudiante nuevoEstudiante = new Estudiante(
                                                        nombre,
                                                        id,
                                                        email,
                                                        semestre);

                                        gestorEstudiantes.registrarEstudiante(
                                                        nuevoEstudiante);

                                        break;

                                // --------------------------------------
                                // 2. BUSCAR ESTUDIANTE
                                // --------------------------------------

                                case 2:

                                        System.out.println("\n===== BUSCAR ESTUDIANTE =====");

                                        System.out.print("Ingrese el ID: ");
                                        String idBuscar = scanner.nextLine();

                                        Estudiante encontrado = gestorEstudiantes.buscarEstudiante(idBuscar);

                                        if (encontrado != null) {
                                                encontrado.mostrarInformacion();
                                        } else {
                                                System.out.println("Estudiante no encontrado.");
                                        }

                                        break;

                                // --------------------------------------
                                // 3. LISTAR ESTUDIANTES
                                // --------------------------------------

                                case 3:

                                        System.out.println("\n===== LISTADO DE ESTUDIANTES =====");

                                        gestorEstudiantes.listarEstudiantes();

                                        break;

                                // --------------------------------------
                                // 4. ELIMINAR ESTUDIANTE
                                // --------------------------------------

                                case 4:

                                        System.out.println("\n===== ELIMINAR ESTUDIANTE =====");

                                        System.out.println(
                                                        "Esta opcion se conectara con el sistema de deshacer.");

                                        break;

                                // --------------------------------------
                                // 5. CREAR MATERIA
                                // --------------------------------------

                                case 5:

                                        System.out.println("\n===== CREAR MATERIA =====");

                                        System.out.print("Codigo: ");
                                        String codigoMateria = scanner.nextLine();

                                        System.out.print("Nombre: ");
                                        String nombreMateria = scanner.nextLine();

                                        System.out.print("Creditos: ");
                                        int creditos = scanner.nextInt();

                                        System.out.print("Cupos maximos: ");
                                        int cupos = scanner.nextInt();
                                        scanner.nextLine();

                                        Materia nuevaMateria = new Materia(
                                                        codigoMateria,
                                                        nombreMateria,
                                                        creditos,
                                                        cupos);

                                        gestorMaterias.registrarMateria(nuevaMateria);

                                        break;

                                // --------------------------------------
                                // 6. AGREGAR PRERREQUISITO
                                // --------------------------------------

                                case 6:

                                        System.out.println("\n===== AGREGAR PRERREQUISITO =====");

                                        System.out.println(
                                                        "Conectaremos esta opcion con las listas enlazadas de materias.");

                                        break;

                                // --------------------------------------
                                // 7. MOSTRAR PRERREQUISITOS
                                // --------------------------------------

                                case 7:

                                        System.out.println("\n===== MOSTRAR PRERREQUISITOS =====");

                                        System.out.println(
                                                        "Esta opcion se conectara en el siguiente paso.");

                                        break;

                                // --------------------------------------
                                // 8. INSCRIBIR ESTUDIANTE
                                // --------------------------------------

                                case 8:

                                        System.out.println("\n===== INSCRIBIR ESTUDIANTE =====");

                                        System.out.print("ID del estudiante: ");
                                        String idInscripcion = scanner.nextLine();

                                        System.out.print("Codigo de la materia: ");
                                        String materiaInscripcion = scanner.nextLine();

                                        OperacionInscripcion operacion = new OperacionInscripcion(
                                                        servicioInscripcion,
                                                        idInscripcion,
                                                        materiaInscripcion);

                                        try {

                                                gestorOperaciones.ejecutarOperacion(operacion);

                                        } catch (IllegalStateException e) {

                                                System.out.println(
                                                                "No se pudo realizar la inscripcion: "
                                                                                + e.getMessage());
                                        }

                                        break;

                                // --------------------------------------
                                // 9. CANCELAR INSCRIPCION
                                // --------------------------------------

                                case 9:

                                        System.out.println("\n===== CANCELAR INSCRIPCION =====");

                                        System.out.print("ID del estudiante: ");
                                        String idCancelar = scanner.nextLine();

                                        System.out.print("Codigo de la materia: ");
                                        String materiaCancelar = scanner.nextLine();

                                        servicioInscripcion.cancelarInscripcion(
                                                        idCancelar,
                                                        materiaCancelar);

                                        break;

                                // --------------------------------------
                                // 10. MOSTRAR COLA DE ESPERA
                                // --------------------------------------

                                case 10:

                                        System.out.println("\n===== COLA DE ESPERA =====");

                                        System.out.println(
                                                        "Conectaremos esta opcion con las colas de cada materia.");

                                        break;

                                // --------------------------------------
                                // 11. RESERVAR HORARIO
                                // --------------------------------------

                                case 11:

                                        System.out.println("\n===== RESERVAR HORARIO =====");

                                        System.out.print("Codigo del aula: ");
                                        String aulaReserva = scanner.nextLine();

                                        System.out.print("Dia (0=Domingo, 1=Lunes...6=Sabado): ");
                                        int diaReserva = scanner.nextInt();

                                        System.out.print("Hora (0 a 23): ");
                                        int horaReserva = scanner.nextInt();
                                        scanner.nextLine();

                                        try {

                                                gestorHorarios.reservarHorario(
                                                                aulaReserva,
                                                                diaReserva,
                                                                horaReserva);

                                        } catch (HorarioConflictivoException e) {

                                                System.out.println(
                                                                "Conflicto: " + e.getMessage());
                                        }

                                        break;

                                // --------------------------------------
                                // 12. LIBERAR HORARIO
                                // --------------------------------------

                                case 12:

                                        System.out.println("\n===== LIBERAR HORARIO =====");

                                        System.out.print("Codigo del aula: ");
                                        String aulaLiberar = scanner.nextLine();

                                        System.out.print("Dia: ");
                                        int diaLiberar = scanner.nextInt();

                                        System.out.print("Hora: ");
                                        int horaLiberar = scanner.nextInt();
                                        scanner.nextLine();

                                        gestorHorarios.liberarHorario(
                                                        aulaLiberar,
                                                        diaLiberar,
                                                        horaLiberar);

                                        break;

                                // --------------------------------------
                                // 13. CONSULTAR DISPONIBILIDAD
                                // --------------------------------------

                                case 13:

                                        System.out.println("\n===== CONSULTAR DISPONIBILIDAD =====");

                                        System.out.print("Codigo del aula: ");
                                        String aulaConsulta = scanner.nextLine();

                                        System.out.print("Dia: ");
                                        int diaConsulta = scanner.nextInt();

                                        System.out.print("Hora: ");
                                        int horaConsulta = scanner.nextInt();
                                        scanner.nextLine();

                                        boolean disponible = gestorHorarios.consultarDisponibilidad(
                                                        aulaConsulta,
                                                        diaConsulta,
                                                        horaConsulta);

                                        if (disponible) {
                                                System.out.println("El horario esta disponible.");
                                        } else {
                                                System.out.println("El horario esta ocupado.");
                                        }

                                        break;

                                // --------------------------------------
                                // 14. AGREGAR CONEXION ENTRE EDIFICIOS
                                // --------------------------------------

                                case 14:

                                        System.out.println("\n===== CONEXIONES ENTRE EDIFICIOS =====");

                                        System.out.println(
                                                        "Esta opcion se conectara con GestorRutas.");

                                        break;

                                // --------------------------------------
                                // 15. CALCULAR RUTA MAS CORTA
                                // --------------------------------------

                                case 15:

                                        System.out.println("\n===== RUTA MAS CORTA =====");

                                        System.out.println(
                                                        "Esta opcion se conectara con el algoritmo Dijkstra.");

                                        break;

                                // --------------------------------------
                                // 16. REGISTRAR NOTA
                                // --------------------------------------

                                case 16:

                                        System.out.println("\n===== REGISTRAR NOTA =====");

                                        System.out.println(
                                                        "Esta opcion se conectara con RegistroNotas.");

                                        break;

                                // --------------------------------------
                                // 17. VER REPORTE ACADEMICO
                                // --------------------------------------

                                case 17:

                                        System.out.println("\n===== REPORTE ACADEMICO =====");

                                        System.out.print("ID del estudiante: ");
                                        String idReporte = scanner.nextLine();

                                        Estudiante estudianteReporte = gestorEstudiantes.buscarEstudiante(idReporte);

                                        if (estudianteReporte != null) {
                                                estudianteReporte.mostrarHistorialAcademico();
                                        } else {
                                                System.out.println("Estudiante no encontrado.");
                                        }

                                        break;

                                // --------------------------------------
                                // 18. NAVEGADOR DE REPORTES
                                // --------------------------------------

                                case 18:

                                        System.out.println("\n===== NAVEGADOR DE REPORTES =====");

                                        System.out.println(
                                                        "Esta opcion se conectara con GestorNavegacionReportes.");

                                        break;

                                // --------------------------------------
                                // 19. DESHACER
                                // --------------------------------------

                                case 19:

                                        System.out.println("\n===== DESHACER OPERACION =====");

                                        try {

                                                gestorOperaciones.deshacer();

                                        } catch (PilaDeshacerVaciaException e) {

                                                System.out.println(
                                                                "No se pudo deshacer: " + e.getMessage());
                                        }

                                        break;

                                // --------------------------------------
                                // 20. REHACER
                                // --------------------------------------

                                case 20:

                                        System.out.println("\n===== REHACER OPERACION =====");

                                        try {

                                                gestorOperaciones.rehacer();

                                        } catch (PilaRehacerVaciaException e) {

                                                System.out.println(
                                                                "No se pudo rehacer: " + e.getMessage());
                                        }

                                        break;

                                // --------------------------------------
                                // 21. PROCESAMIENTO CSV
                                // --------------------------------------

                                case 21:

                                        System.out.println("\n===== PROCESAMIENTO BATCH =====");

                                        System.out.print("Ruta del archivo CSV: ");
                                        String rutaCSV = scanner.nextLine();

                                        try {

                                                batch.cargarArchivoCSV(rutaCSV);

                                                batch.procesarSolicitudes(servicioInscripcion);

                                        } catch (ArchivoInvalidoException e) {

                                                System.out.println(
                                                                "Error en el archivo: " + e.getMessage());
                                        }

                                        break;

                                // --------------------------------------
                                // 22. SALIR
                                // --------------------------------------

                                case 22:

                                        System.out.println(
                                                        "\nGracias por utilizar el sistema academico.");

                                        break;

                                // --------------------------------------
                                // OPCION INVALIDA
                                // --------------------------------------

                                default:

                                        System.out.println(
                                                        "\nOpcion invalida. Intente nuevamente.");

                                        break;
                        }

                } while (opcion != 22);

                scanner.close();
        }
}
