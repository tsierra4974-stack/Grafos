import java.util.Scanner;

public class Grafo {
    private int[][] matrizAdyacencia;
    private int numVertices;

    // Constructor: inicializa la matriz de adyacencia con ceros
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    // Agrega una arista entre dos vertices (grafo no dirigido: matriz simetrica)
    public void agregarArista(int origen, int destino) {
        matrizAdyacencia[origen][destino] = 1;
        matrizAdyacencia[destino][origen] = 1;
    }

    // Indica si dos vertices son adyacentes (estan unidos por una arista)
    public boolean sonAdyacentes(int a, int b) {
        return matrizAdyacencia[a][b] == 1;
    }

    // Grado de un vertice = cantidad de vertices adyacentes
    public int grado(int vertice) {
        int grado = 0;
        for (int j = 0; j < numVertices; j++) {
            grado += matrizAdyacencia[vertice][j];
        }
        return grado;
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

    // Cantidad total de aristas (se cuenta solo la mitad superior de la matriz)
    public int contarAristas() {
        int total = 0;
        for (int i = 0; i < numVertices; i++) {
            for (int j = i + 1; j < numVertices; j++) {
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

    // Muestra, para cada vertice, su grado y sus vertices adyacentes
    public void mostrarAdyacentes() {
        for (int i = 0; i < numVertices; i++) {
            System.out.print("Vertice " + i + " (grado " + grado(i) + ") -> adyacentes: ");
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

    // Recorrido en profundidad desde un vertice (marca los vertices alcanzados)
    private void recorrer(int vertice, boolean[] visitado) {
        visitado[vertice] = true;
        for (int j = 0; j < numVertices; j++) {
            if (matrizAdyacencia[vertice][j] == 1 && !visitado[j]) {
                recorrer(j, visitado);
            }
        }
    }

    // Grafo conexo: entre cada dos nodos existe un camino
    public boolean esConexo() {
        boolean[] visitado = new boolean[numVertices];
        recorrer(0, visitado);
        for (int i = 0; i < numVertices; i++) {
            if (!visitado[i]) {
                return false;
            }
        }
        return true;
    }

    // Metodo principal: el numero de vertices y las aristas se ingresan por teclado
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int GRADO = 5; // grado que debe tener el grafo
        System.out.println("EJERCICIO 4: GRAFO NO DIRIGIDO DE GRADO 5, VERTICES POR TECLADO");

        int numVertices;
        do {
            System.out.print("Ingrese el numero de vertices (minimo 6): ");
            numVertices = sc.nextInt();
        } while (numVertices < 6);

        // Cada vertice puede tener como maximo grado 5
        int maxAristas = Math.min(numVertices * (numVertices - 1) / 2, numVertices * GRADO / 2);
        int numAristas;
        do {
            System.out.print("Ingrese el numero de aristas (" + GRADO + " a " + maxAristas + "): ");
            numAristas = sc.nextInt();
        } while (numAristas < GRADO || numAristas > maxAristas);

        Grafo grafo;
        do {
            grafo = new Grafo(numVertices);
            int i = 0;
            while (i < numAristas) {
                System.out.println("Arista " + (i + 1) + " (vertices de 0 a " + (numVertices - 1) + ")");
                System.out.print("  Origen: ");
                int origen = sc.nextInt();
                System.out.print("  Destino: ");
                int destino = sc.nextInt();

                if (origen < 0 || origen >= numVertices || destino < 0 || destino >= numVertices) {
                    System.out.println("  Vertice invalido, intente de nuevo.");
                } else if (origen == destino) {
                    System.out.println("  No se permite unir un vertice consigo mismo.");
                } else if (grafo.sonAdyacentes(origen, destino)) {
                    System.out.println("  Esa arista ya fue ingresada.");
                } else if (grafo.grado(origen) >= GRADO || grafo.grado(destino) >= GRADO) {
                    System.out.println("  Un vertice no puede tener grado mayor que " + GRADO + ".");
                } else {
                    grafo.agregarArista(origen, destino);
                    i++;
                }
            }
            if (grafo.gradoGrafo() != GRADO) {
                System.out.println("\nEl grafo ingresado tiene grado " + grafo.gradoGrafo()
                        + " y se requiere grado " + GRADO + ". Ingrese las aristas nuevamente.\n");
            }
        } while (grafo.gradoGrafo() != GRADO);

        System.out.println("\nMatriz de Adyacencia:");
        grafo.mostrarMatriz();

        System.out.println("\nGrado y vertices adyacentes:");
        grafo.mostrarAdyacentes();

        System.out.println("\nNumero de vertices: " + numVertices);
        System.out.println("Numero de aristas: " + grafo.contarAristas());
        System.out.println("Grado del grafo (mayor grado de sus vertices): " + grafo.gradoGrafo());
        grafo.mostrarVerticesConGrado(GRADO);
        System.out.println("El grafo es conexo: " + (grafo.esConexo() ? "Si" : "No"));
        sc.close();
    }
}
