package T4_A4_BarriosRomeroEduardoDaniel;

public class Arco {

    int destino;
    double peso;

    // Constructor
    public Arco(int destino) {
        this.destino = destino;
        peso = 1;
    }

    // Constructor con peso
    public Arco(int destino, double peso) {
        this.destino = destino;
        this.peso = peso;
    }

    // Obtener destino
    public int getDestino() {
        return destino;
    }

    // Obtener peso
    public double getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return String.valueOf(destino);
    }
}

