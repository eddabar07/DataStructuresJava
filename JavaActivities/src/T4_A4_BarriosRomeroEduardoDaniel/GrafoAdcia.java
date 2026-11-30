package T4_A4_BarriosRomeroEduardoDaniel;

public class GrafoAdcia {

    int numVerts;
    static int maxVerts = 20;
    VerticeAdy[] tablAdc;

    // Constructor
    public GrafoAdcia() {
        this(maxVerts);
    }

    public GrafoAdcia(int mx) {
        tablAdc = new VerticeAdy[mx];
        numVerts = 0;
        maxVerts = mx;
    }

    // Agregar vertice
    public void nuevoVertice(String nom) {

        if (numVertice(nom) == -1 && numVerts < tablAdc.length) {
            VerticeAdy v = new VerticeAdy(nom);
            v.asigVert(numVerts);
            tablAdc[numVerts] = v;
            numVerts++;
        } else {
            System.out.println("Vertice repetido o capacidad maxima alcanzada");
        }
    }

    // Buscar vertice
    public int numVertice(String nom) {

        for (int i = 0; i < numVerts; i++) {
            if (tablAdc[i].nombre.equals(nom)) {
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

        if (!adyacente(va, vb)) {
            tablAdc[va].lad.add(new Arco(vb));
        }
    }

    // Comprobar adyacencia
    public boolean adyacente(String a, String b) throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va == -1 || vb == -1) {
            throw new Exception("Vertice no existe");
        }

        return adyacente(va, vb);
    }

    // Comprobar adyacencia mediante numeros
    public boolean adyacente(int va, int vb) {

        if (va < 0 || vb < 0 || va >= numVerts || vb >= numVerts) {
            return false;
        }

        for (Arco arco : tablAdc[va].lad) {
            if (arco.destino == vb) {
                return true;
            }
        }

        return false;
    }

    // Eliminar arco
    public void borraArco(String a, String b) throws Exception {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va == -1 || vb == -1) {
            throw new Exception("Vertice no existe");
        }

        for (int i = 0; i < tablAdc[va].lad.size(); i++) {

            if (tablAdc[va].lad.get(i).destino == vb) {
                tablAdc[va].lad.remove(i);
                return;
            }
        }
    }

    // Eliminar vertice
    public void borraVertice(String nom) throws Exception {

        int pos = numVertice(nom);

        if (pos == -1) {
            throw new Exception("Vertice no existe");
        }

        // Eliminar conexiones que llegan al vertice
        for (int i = 0; i < numVerts; i++) {

            for (int j = 0; j < tablAdc[i].lad.size(); j++) {

                if (tablAdc[i].lad.get(j).destino == pos) {
                    tablAdc[i].lad.remove(j);
                    j--;
                }
            }
        }

        // Eliminar el vertice
        for (int i = pos; i < numVerts - 1; i++) {
            tablAdc[i] = tablAdc[i + 1];
        }

        tablAdc[numVerts - 1] = null;
        numVerts--;

        // Ajustar destinos de arcos
        for (int i = 0; i < numVerts; i++) {

            tablAdc[i].asigVert(i);

            for (Arco arco : tablAdc[i].lad) {

                if (arco.destino > pos) {
                    arco.destino--;
                }
            }
        }
    }

    // Numero de vertices
    public int numeroDeVertices() {
        return numVerts;
    }

    // Mostrar listas
    public void mostrarGrafo() {

        if (numVerts == 0) {
            System.out.println("Grafo vacio");
            return;
        }

        for (int i = 0; i < numVerts; i++) {

            System.out.print(tablAdc[i].nombre + " -> ");

            for (Arco arco : tablAdc[i].lad) {
                System.out.print(tablAdc[arco.destino].nombre + " -> ");
            }

            System.out.println("null");
        }
    }
}
