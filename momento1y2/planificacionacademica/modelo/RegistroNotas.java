
package momento1y2.planificacionacademica.modelo;

public class RegistroNotas {

    private Double[][] notas;
    private String[][] codigosMaterias;

    public RegistroNotas() {
        notas = new Double[10][20];
        codigosMaterias = new String[10][20];
    }

    public Double[][] getNotas() {
        return notas;
    }

    // Registrar código de materia y nota.
    public void registrarNota(
            int semestre,
            int posicionMateria,
            String codigoMateria,
            Double nota) {

        if (semestre < 1 || semestre > 10) {
            throw new IllegalArgumentException(
                "El semestre debe estar entre 1 y 10."
            );
        }

        if (posicionMateria < 0 || posicionMateria >= 20) {
            throw new IllegalArgumentException(
                "La posición debe estar entre 0 y 19."
            );
        }

        if (codigoMateria == null || codigoMateria.isBlank()) {
            throw new IllegalArgumentException(
                "El código de materia no puede estar vacío."
            );
        }

        if (nota == null || nota < 0 || nota > 5) {
            throw new IllegalArgumentException(
                "La nota debe estar entre 0 y 5."
            );
        }

        notas[semestre - 1][posicionMateria] = nota;
        codigosMaterias[semestre - 1][posicionMateria] = codigoMateria;

        System.out.println("Nota registrada correctamente.");
    }

    // Calcular promedio de un semestre.
    public double calcularPromedioSemestre(int semestre) {

        if (semestre < 1 || semestre > 10) {
            throw new IllegalArgumentException(
                "El semestre debe estar entre 1 y 10."
            );
        }

        double suma = 0;
        int cantidad = 0;

        for (int i = 0; i < 20; i++) {

            Double nota = notas[semestre - 1][i];

            if (nota != null) {
                suma += nota;
                cantidad++;
            }
        }

        if (cantidad == 0) {
            throw new IllegalStateException(
                "No hay notas registradas en ese semestre."
            );
        }

        return suma / cantidad;
    }

    // Calcular promedio acumulado.
    public double calcularPromedioAcumulado() {

        double suma = 0;
        int cantidad = 0;

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 20; j++) {

                if (notas[i][j] != null) {
                    suma += notas[i][j];
                    cantidad++;
                }
            }
        }

        if (cantidad == 0) {
            throw new IllegalStateException(
                "No hay notas registradas."
            );
        }

        return suma / cantidad;
    }

    // Mostrar materias reprobadas.
    public void mostrarMateriasReprobadas() {

        boolean hayReprobadas = false;

        System.out.println("\n===== MATERIAS REPROBADAS =====");

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 20; j++) {

                Double nota = notas[i][j];

                if (nota != null && nota < 3.0) {

                    System.out.println(
                        "Semestre: " + (i + 1)
                        + " | Materia: " + codigosMaterias[i][j]
                        + " | Nota: " + nota
                    );

                    hayReprobadas = true;
                }
            }
        }

        if (!hayReprobadas) {
            System.out.println("No hay materias reprobadas.");
        }
    }
}