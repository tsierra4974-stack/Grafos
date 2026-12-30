import java.util.Scanner;

public class Grafo {
    private int[][] matrizAdyacencia;
    private int numVertices;

    // Constructor: inicializa la matriz de adyacencia con ceros
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    // Agrega un arco dirigido origen -> destino (solo se actualiza una posicion)
    public void agregarArco(int origen, int destino) {
        matrizAdyacencia[origen][destino] = 1;
    }

    // Indica si existe un arco origen -> destino
    public boolean hayArco(int origen, int destino) {
        return matrizAdyacencia[origen][destino] == 1;
    }

    // Grado de salida = cantidad de arcos que salen del vertice (suma de la fila)
    public int gradoSalida(int vertice) {
        int grado = 0;
        for (int j = 0; j < numVertices; j++) {
            grado += matrizAdyacencia[vertice][j];
        }
        return grado;
    }

    // Grado de entrada = cantidad de arcos que llegan al vertice (suma de la columna)
    public int gradoEntrada(int vertice) {
        int grado = 0;
        for (int i = 0; i < numVertices; i++) {
            grado += matrizAdyacencia[i][vertice];
        }
        return grado;
    }

    // Grado del vertice = grado de entrada + grado de salida
    public int grado(int vertice) {
        return gradoEntrada(vertice) + gradoSalida(vertice);
    }

    // Devuelve el vertice con mayor grado
    public int verticeMayorGrado() {
        int mayor = 0;
        for (int i = 1; i < numVertices; i++) {
            if (grado(i) > grado(mayor)) {
                mayor = i;
            }
        }
        return mayor;
    }

    // Grado del grafo = mayor grado entre todos sus vertices
    public int gradoGrafo() {
        return grado(verticeMayorGrado());
    }

    // Muestra los vertices cuyo grado es igual a k
    public void mostrarVerticesConGrado(int k) {
        System.out.print("Vertices de grado " + k + ": ");
        boolean hay = false;
        for (int i = 0; i < numVertices; i++) {
            if (grado(i) == k) {
                System.out.print(i + " ");
                hay = true;
            }
        }
        if (!hay) {
            System.out.print("ninguno");
        }
        System.out.println();
    }

    // Cantidad total de arcos del grafo
    public int contarArcos() {
        int total = 0;
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                total += matrizAdyacencia[i][j];
            }
        }
        return total;
    }

    // Metodo para mostrar la matriz de adyacencia
    public void mostrarMatriz() {
        System.out.print("     ");
        for (int j = 0; j < numVertices; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();
        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%3d |", i);
            for (int j = 0; j < numVertices; j++) {
                System.out.printf("%3d", matrizAdyacencia[i][j]);
            }
            System.out.println();
        }
    }

    // Muestra, para cada vertice, sus grados y los vertices a los que llega
    public void mostrarSucesores() {
        for (int i = 0; i < numVertices; i++) {
            System.out.print("Vertice " + i + " (salida " + gradoSalida(i) + ", entrada "
                    + gradoEntrada(i) + ", grado " + grado(i) + ") -> llega a: ");
            boolean hay = false;
            for (int j = 0; j < numVertices; j++) {
                if (matrizAdyacencia[i][j] == 1) {
                    System.out.print(j + " ");
                    hay = true;
                }
            }
            if (!hay) {
                System.out.print("ninguno");
            }
            System.out.println();
        }
    }

    // Recorrido en profundidad siguiendo el sentido de los arcos
    private void recorrer(int vertice, boolean[] visitado) {
        visitado[vertice] = true;
        for (int j = 0; j < numVertices; j++) {
            if (matrizAdyacencia[vertice][j] == 1 && !visitado[j]) {
                recorrer(j, visitado);
            }
        }
    }

    // Indica si existe un camino dirigido desde origen hasta destino
    public boolean hayCamino(int origen, int destino) {
        boolean[] visitado = new boolean[numVertices];
        recorrer(origen, visitado);
        return visitado[destino];
    }

    // Fuertemente conexo: desde cualquier vertice se puede llegar a todos los demas
    public boolean esFuertementeConexo() {
        for (int i = 0; i < numVertices; i++) {
            boolean[] visitado = new boolean[numVertices];
            recorrer(i, visitado);
            for (int j = 0; j < numVertices; j++) {
                if (!visitado[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    // Metodo principal: el numero de vertices y las arcos se ingresan por teclado
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int GRADO = 5; // grado que debe tener el grafo
        System.out.println("EJERCICIO 5: GRAFO DIRIGIDO DE GRADO 5, VERTICES POR TECLADO");

        int numVertices;
        do {
            System.out.print("Ingrese el numero de vertices (minimo 6): ");
            numVertices = sc.nextInt();
        } while (numVertices < 6);

        // Cada vertice puede tener como maximo grado 5
        int maxArcos = Math.min(numVertices * (numVertices - 1), numVertices * GRADO / 2);
        int numArcos;
        do {
            System.out.print("Ingrese el numero de arcos (" + GRADO + " a " + maxArcos + "): ");
            numArcos = sc.nextInt();
        } while (numArcos < GRADO || numArcos > maxArcos);

        Grafo grafo;
        do {
            grafo = new Grafo(numVertices);
            int i = 0;
            while (i < numArcos) {
                System.out.println("Arco " + (i + 1) + " (vertices de 0 a " + (numVertices - 1) + ")");
                System.out.print("  Origen: ");
                int origen = sc.nextInt();
                System.out.print("  Destino: ");
                int destino = sc.nextInt();

                if (origen < 0 || origen >= numVertices || destino < 0 || destino >= numVertices) {
                    System.out.println("  Vertice invalido, intente de nuevo.");
                } else if (origen == destino) {
                    System.out.println("  No se permite unir un vertice consigo mismo.");
                } else if (grafo.hayArco(origen, destino)) {
                    System.out.println("  Esa arco ya fue ingresada.");
                } else if (grafo.grado(origen) >= GRADO || grafo.grado(destino) >= GRADO) {
                    System.out.println("  Un vertice no puede tener grado mayor que " + GRADO + ".");
                } else {
                    grafo.agregarArco(origen, destino);
                    i++;
                }
            }
            if (grafo.gradoGrafo() != GRADO) {
                System.out.println("\nEl grafo ingresado tiene grado " + grafo.gradoGrafo()
                        + " y se requiere grado " + GRADO + ". Ingrese las arcos nuevamente.\n");
            }
        } while (grafo.gradoGrafo() != GRADO);

        System.out.println("\nMatriz de Adyacencia (fila = origen, columna = destino):");
        grafo.mostrarMatriz();

        System.out.println("\nGrados y vertices a los que llega cada vertice:");
        grafo.mostrarSucesores();

        System.out.println("\nNumero de vertices: " + numVertices);
        System.out.println("Numero de arcos: " + grafo.contarArcos());
        System.out.println("Grado del grafo (mayor grado de sus vertices): " + grafo.gradoGrafo());
        grafo.mostrarVerticesConGrado(GRADO);
        System.out.println("Fuertemente conexo: " + (grafo.esFuertementeConexo() ? "Si" : "No"));
        sc.close();
    }
}
