package T4_A4_BarriosRomeroEduardoDaniel;

import java.util.ArrayList;

public class VerticeAdy {

    String nombre;
    int numVertice;
    ArrayList<Arco> lad;

    // Constructor
    public VerticeAdy(String nombre) {
        this.nombre = nombre;
        numVertice = -1;
        lad = new ArrayList<>();
    }

    // Obtener nombre
    public String nomVertice() {
        return nombre;
    }

    // Asignar numero
    public void asigVert(int num) {
        numVertice = num;
    }

    // Obtener lista de adyacencia
    public ArrayList<Arco> getLad() {
        return lad;
    }

    @Override
    public String toString() {
        return nombre + " (" + numVertice + ")";
    }
}

