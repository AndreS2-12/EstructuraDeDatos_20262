
package momento1y2.planificacionacademica.modelo;

public class SolicitudInscripcion {

    private String idEstudiante;
    private String codigoMateria;

    public SolicitudInscripcion(String idEstudiante, String codigoMateria) {

        if (idEstudiante == null || idEstudiante.isBlank()) {
            throw new IllegalArgumentException("El ID del estudiante es obligatorio.");
        }

        if (codigoMateria == null || codigoMateria.isBlank()) {
            throw new IllegalArgumentException("El código de la materia es obligatorio.");
        }

        this.idEstudiante = idEstudiante;
        this.codigoMateria = codigoMateria;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public String getCodigoMateria() {
        return codigoMateria;
    }
}