package T4_A4_BarriosRomeroEduardoDaniel;

public class Vertice {

    String nombre;
    int numVertice;

    // Constructor
    public Vertice(String nombre) {
        this.nombre = nombre;
        numVertice = -1;
    }

    // Obtener nombre
    public String nomVertice() {
        return nombre;
    }

    // Comparar vertices
    public boolean equals(Vertice otro) {
        return nombre.equals(otro.nombre);
    }

    // Asignar numero
    public void asigVert(int num) {
        numVertice = num;
    }

    // Mostrar vertice
    @Override
    public String toString() {
        return nombre + " (" + numVertice + ")";
    }
}

