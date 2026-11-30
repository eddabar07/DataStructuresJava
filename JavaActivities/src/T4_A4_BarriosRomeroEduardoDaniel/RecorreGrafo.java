package T4_A4_BarriosRomeroEduardoDaniel;

import java.util.Queue;
import java.util.LinkedList;

public class RecorreGrafo {

    // ---------- ANCHURA CON MATRIZ ----------
    public static void recorrerAnchura(GrafoMatriz g, String origen)
            throws Exception {

        int v = g.numVertice(origen);

        if (v == -1) {
            throw new Exception("Vertice origen no existe");
        }

        boolean[] visitado = new boolean[g.numeroDeVertices()];
        Queue<Integer> cola = new LinkedList<>();

        visitado[v] = true;
        cola.add(v);

        while (!cola.isEmpty()) {

            int w = cola.remove();

            System.out.print(g.verts[w].nombre + " ");

            for (int u = 0; u < g.numeroDeVertices(); u++) {

                if (g.matAd[w][u] == 1 && !visitado[u]) {
                    visitado[u] = true;
                    cola.add(u);
                }
            }
        }

        System.out.println();
    }

    // ---------- PROFUNDIDAD CON MATRIZ ----------
    public static void recorrerProfundidad(GrafoMatriz g, String origen)
            throws Exception {

        int v = g.numVertice(origen);

        if (v == -1) {
            throw new Exception("Vertice origen no existe");
        }

        boolean[] visitado = new boolean[g.numeroDeVertices()];

        profundidadMatriz(g, v, visitado);

        System.out.println();
    }

    private static void profundidadMatriz(
            GrafoMatriz g, int v, boolean[] visitado) {

        visitado[v] = true;

        System.out.print(g.verts[v].nombre + " ");

        for (int u = 0; u < g.numeroDeVertices(); u++) {

            if (g.matAd[v][u] == 1 && !visitado[u]) {
                profundidadMatriz(g, u, visitado);
            }
        }
    }

    // ---------- ANCHURA CON LISTAS ----------
    public static void recorrerAnchura(GrafoAdcia g, String origen)
            throws Exception {

        int v = g.numVertice(origen);

        if (v == -1) {
            throw new Exception("Vertice origen no existe");
        }

        boolean[] visitado = new boolean[g.numeroDeVertices()];
        Queue<Integer> cola = new LinkedList<>();

        visitado[v] = true;
        cola.add(v);

        while (!cola.isEmpty()) {

            int w = cola.remove();

            System.out.print(g.tablAdc[w].nombre + " ");

            for (Arco arco : g.tablAdc[w].lad) {

                int u = arco.getDestino();

                if (!visitado[u]) {
                    visitado[u] = true;
                    cola.add(u);
                }
            }
        }

        System.out.println();
    }

    // ---------- PROFUNDIDAD CON LISTAS ----------
    public static void recorrerProfundidad(GrafoAdcia g, String origen)
            throws Exception {

        int v = g.numVertice(origen);

        if (v == -1) {
            throw new Exception("Vertice origen no existe");
        }

        boolean[] visitado = new boolean[g.numeroDeVertices()];

        profundidadLista(g, v, visitado);

        System.out.println();
    }

    private static void profundidadLista(
            GrafoAdcia g, int v, boolean[] visitado) {

        visitado[v] = true;

        System.out.print(g.tablAdc[v].nombre + " ");

        for (Arco arco : g.tablAdc[v].lad) {

            int u = arco.getDestino();

            if (!visitado[u]) {
                profundidadLista(g, u, visitado);
            }
        }
    }
}

