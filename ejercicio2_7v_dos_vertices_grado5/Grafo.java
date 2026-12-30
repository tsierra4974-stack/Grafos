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

    // Metodo principal para probar la clase Grafo
    public static void main(String[] args) {
        System.out.println("EJERCICIO 2: GRAFO NO DIRIGIDO DE 7 VERTICES Y GRADO 5 (DOS VERTICES DE GRADO 5)");
        int numVertices = 7;
        Grafo grafo = new Grafo(numVertices);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(1, 4);
        grafo.agregarArista(1, 6);
        grafo.agregarArista(5, 6);

        System.out.println("\nMatriz de Adyacencia:");
        grafo.mostrarMatriz();

        System.out.println("\nGrado y vertices adyacentes:");
        grafo.mostrarAdyacentes();

        System.out.println("\nNumero de vertices: " + numVertices);
        System.out.println("Numero de aristas: " + grafo.contarAristas());
        System.out.println("Grado del grafo (mayor grado de sus vertices): " + grafo.gradoGrafo());
        grafo.mostrarVerticesConGrado(5);
        System.out.println("Los vertices 0 y 1 son adyacentes: " + (grafo.sonAdyacentes(0, 1) ? "Si" : "No"));
        System.out.println("El grafo es conexo: " + (grafo.esConexo() ? "Si" : "No"));
    }
}
