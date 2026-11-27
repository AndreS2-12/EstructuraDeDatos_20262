
package momento1y2.planificacionacademica.modelo;

import java.util.LinkedList;

public class Estudiante extends Persona {

    private int semestre;
    private LinkedList<String> historialMaterias;
    private RegistroNotas registroNotas;

    public Estudiante(
            String nombre,
            String id,
            String email,
            int semestre) {

        super(nombre, id, email);

        this.semestre = semestre;
        this.historialMaterias = new LinkedList<>();
        this.registroNotas = new RegistroNotas();
    }

    // Obtener el semestre del estudiante
    public int getSemestre() {
        return semestre;
    }

    // Modificar el semestre del estudiante
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    // Obtener el historial de materias
    public LinkedList<String> getHistorialMaterias() {
        return historialMaterias;
    }

    // Obtener el registro de notas
    public RegistroNotas getRegistroNotas() {
        return registroNotas;
    }

    // Registrar una nota en el historial académico
    public void registrarNota(
            int semestre,
            int posicionMateria,
            String codigoMateria,
            Double nota) {

        registroNotas.registrarNota(
            semestre,
            posicionMateria,
            codigoMateria,
            nota
        );
    }

    // Mostrar la información general del estudiante
    @Override
    public void mostrarInformacion() {

        System.out.println("\n===== INFORMACION DEL ESTUDIANTE =====");
        System.out.println("Nombre: " + getNombre());
        System.out.println("ID: " + getId());
        System.out.println("Email: " + getEmail());
        System.out.println("Semestre: " + semestre);
    }

    // Mostrar el historial académico completo
    public void mostrarHistorialAcademico() {

        System.out.println("\n===== HISTORIAL ACADEMICO =====");
        System.out.println("Estudiante: " + getNombre());
        System.out.println("ID: " + getId());

        registroNotas.mostrarHistorialAcademico();
    }
}
