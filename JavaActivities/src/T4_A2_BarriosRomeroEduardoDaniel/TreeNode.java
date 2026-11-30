package T4_A2_BarriosRomeroEduardoDaniel;

public class TreeNode {
    
    // Declaración de variables
    private TreeNode nodoIzquierdo;
    private int dato;
    private TreeNode nodoDerecho;

    // Constructor
    public TreeNode(int dato){
        this.dato = dato;
    }

    // Getters y Setters
    public TreeNode getNodoIzquierdo() {
        return nodoIzquierdo;
    }

    public void setNodoIzquierdo(TreeNode nodoIzquierdo) {
        this.nodoIzquierdo = nodoIzquierdo;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public TreeNode getNodoDerecho() {
        return nodoDerecho;
    }

    public void setNodoDerecho(TreeNode nodoDerecho) {
        this.nodoDerecho = nodoDerecho;
    }

    // toString
    @Override
    public String toString() {
        return "TreeNode [nodoIzquierdo=" + nodoIzquierdo + ", dato=" + dato + ", nodoDerecho=" + nodoDerecho + "]";
    }

}
