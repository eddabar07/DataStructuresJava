package T4_A4_BarriosRomeroEduardoDaniel;

public class GrafoMatriz {

    int numVerts;
    static int MaxVerts = 20;
    Vertice[] verts;
    int[][] matAd;

    // Constructor
    public GrafoMatriz() {
        this(MaxVerts);
    }

    public GrafoMatriz(int mx) {
        matAd = new int[mx][mx];
        verts = new Vertice[mx];
        numVerts = 0;
    }

    // Agregar vertice
    public void nuevoVertice(String nom) {

        if (numVertice(nom) == -1 && numVerts < verts.length) {
            Vertice v = new Vertice(nom);
            v.asigVert(numVerts);
            verts[numVerts] = v;
            numVerts++;
        } else {
            System.out.println("Vertice repetido o capacidad maxima alcanzada");
        }
    }

    // Buscar vertice
    public int numVertice(String nom) {

        for (int i = 0; i < numVerts; i++) {
            if (verts[i].nombre.equals(nom)) {
                return i;
            }
        }

        return -1;
    }

    // Agregar arco
    public void nuevoArco(String a, String b) throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va == -1 || vb == -1) {
            throw new Exception("Vertice no existe");
        }

        matAd[va][vb] = 1;
    }

    // Comprobar adyacencia
    public boolean adyacente(String a, String b) throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va == -1 || vb == -1) {
            throw new Exception("Vertice no existe");
        }

        return matAd[va][vb] == 1;
    }

    // Eliminar arco
    public void borraArco(String a, String b) throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va == -1 || vb == -1) {
            throw new Exception("Vertice no existe");
        }

        matAd[va][vb] = 0;
    }

    // Eliminar vertice
    public void borraVertice(String nom) throws Exception {

        int pos = numVertice(nom);

        if (pos == -1) {
            throw new Exception("Vertice no existe");
        }

        // Recorrer vertices y moverlos
        for (int i = pos; i < numVerts - 1; i++) {
            verts[i] = verts[i + 1];
        }

        verts[numVerts - 1] = null;

        // Recorrer filas
        for (int i = pos; i < numVerts - 1; i++) {
            for (int j = 0; j < numVerts; j++) {
                matAd[i][j] = matAd[i + 1][j];
            }
        }

        // Recorrer columnas
        for (int j = pos; j < numVerts - 1; j++) {
            for (int i = 0; i < numVerts - 1; i++) {
                matAd[i][j] = matAd[i][j + 1];
            }
        }

        // Limpiar ultima fila y columna
        for (int i = 0; i < numVerts; i++) {
            matAd[numVerts - 1][i] = 0;
            matAd[i][numVerts - 1] = 0;
        }

        numVerts--;

        // Actualizar numeracion
        for (int i = 0; i < numVerts; i++) {
            verts[i].asigVert(i);
        }
    }

    // Obtener numero de vertices
    public int numeroDeVertices() {
        return numVerts;
    }

    // Mostrar matriz
    public void mostrarMatriz() {

        if (numVerts == 0) {
            System.out.println("Grafo vacio");
            return;
        }

        System.out.print("   ");

        for (int i = 0; i < numVerts; i++) {
            System.out.print(verts[i].nombre + " ");
        }

        System.out.println();

        for (int i = 0; i < numVerts; i++) {

            System.out.print(verts[i].nombre + "  ");

            for (int j = 0; j < numVerts; j++) {
                System.out.print(matAd[i][j] + " ");
            }

            System.out.println();
        }
    }
}
