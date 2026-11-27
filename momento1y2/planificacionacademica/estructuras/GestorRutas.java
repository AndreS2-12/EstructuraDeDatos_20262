
package momento1y2.planificacionacademica.estructuras;

import java.util.LinkedList;

import momento1y2.planificacionacademica.modelo.Edificio;

public class GestorRutas {

    private GestorEdificios gestorEdificios;
    private int[][] distancias;

    public GestorRutas(GestorEdificios gestorEdificios) {

        if (gestorEdificios == null) {
            throw new IllegalArgumentException(
                "El gestor de edificios no puede ser nulo."
            );
        }

        this.gestorEdificios = gestorEdificios;

        int cantidad = gestorEdificios.cantidadEdificios();

        if (cantidad < 5) {
            throw new IllegalArgumentException(
                "La universidad debe tener al menos cinco edificios."
            );
        }

        distancias = new int[cantidad][cantidad];
    }

    public void agregarConexion(
            String codigoOrigen,
            String codigoDestino,
            int distancia) {

        if (distancia <= 0) {
            throw new IllegalArgumentException(
                "La distancia debe ser mayor que cero."
            );
        }

        int origen = gestorEdificios.obtenerIndice(codigoOrigen);
        int destino = gestorEdificios.obtenerIndice(codigoDestino);

        if (origen == -1 || destino == -1) {
            throw new IllegalArgumentException(
                "No se encontró uno de los edificios."
            );
        }

        distancias[origen][destino] = distancia;
        distancias[destino][origen] = distancia;

        System.out.println("Conexión registrada correctamente.");
    }

    public void mostrarMatriz() {

        System.out.println("\n===== MATRIZ DE DISTANCIAS =====");

        for (int i = 0; i < distancias.length; i++) {

            for (int j = 0; j < distancias[i].length; j++) {

                System.out.printf("%10d", distancias[i][j]);
            }

            System.out.println();
        }
    }

    public void calcularRutaMasCorta(
            String codigoOrigen,
            String codigoDestino) {

        int origen = gestorEdificios.obtenerIndice(codigoOrigen);
        int destino = gestorEdificios.obtenerIndice(codigoDestino);

        if (origen == -1 || destino == -1) {
            System.out.println("Uno de los edificios no existe.");
            return;
        }

        int cantidad = distancias.length;

        int[] distanciaMinima = new int[cantidad];
        boolean[] visitados = new boolean[cantidad];
        int[] anterior = new int[cantidad];

        // Inicializar los arreglos.
        for (int i = 0; i < cantidad; i++) {
            distanciaMinima[i] = Integer.MAX_VALUE;
            visitados[i] = false;
            anterior[i] = -1;
        }

        distanciaMinima[origen] = 0;

        // Algoritmo de Dijkstra.
        for (int i = 0; i < cantidad; i++) {

            int actual = -1;
            int menorDistancia = Integer.MAX_VALUE;

            // Buscar el edificio no visitado más cercano.
            for (int j = 0; j < cantidad; j++) {

                if (!visitados[j]
                        && distanciaMinima[j] < menorDistancia) {

                    menorDistancia = distanciaMinima[j];
                    actual = j;
                }
            }

            // No quedan edificios alcanzables.
            if (actual == -1) {
                break;
            }

            visitados[actual] = true;

            // Actualizar las distancias de los vecinos.
            for (int j = 0; j < cantidad; j++) {

                if (!visitados[j]
                        && distancias[actual][j] > 0
                        && distanciaMinima[actual] != Integer.MAX_VALUE) {

                    int nuevaDistancia =
                            distanciaMinima[actual]
                            + distancias[actual][j];

                    if (nuevaDistancia < distanciaMinima[j]) {

                        distanciaMinima[j] = nuevaDistancia;
                        anterior[j] = actual;
                    }
                }
            }
        }

        // Verificar si existe una ruta.
        if (distanciaMinima[destino] == Integer.MAX_VALUE) {
            System.out.println("No existe una ruta entre los edificios.");
            return;
        }

        // Reconstruir el camino.
        LinkedList<Integer> camino = new LinkedList<>();

        int actual = destino;

        while (actual != -1) {
            camino.addFirst(actual);
            actual = anterior[actual];
        }

        // Mostrar el resultado.
        LinkedList<Edificio> edificios =
                gestorEdificios.listarEdificios();

        System.out.println("\n===== RUTA MAS CORTA =====");

        for (int i = 0; i < camino.size(); i++) {

            int indice = camino.get(i);

            System.out.print(
                edificios.get(indice).getNombre()
            );

            if (i < camino.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();

        System.out.println(
            "Distancia total: "
            + distanciaMinima[destino]
            + " metros"
        );
    }
}
