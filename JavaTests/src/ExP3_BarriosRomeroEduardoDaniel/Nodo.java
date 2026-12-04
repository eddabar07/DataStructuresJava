package ExP3_BarriosRomeroEduardoDaniel;

public class Nodo {
    // Variable declaration
    private Nodo nodoIzquierdo;
    private Alumno alumno;
    private Nodo nodoDerecho;

    // Constructor
    public Nodo(Alumno alumno){
        this.alumno = alumno;
    }

    // Getter's and Setter's
    public Nodo getnodoIzquierdo() {
        return nodoIzquierdo;
    }

    public void setnodoIzquierdo(Nodo nodoIzquierdo) {
        this.nodoIzquierdo = nodoIzquierdo;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setaAumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Nodo getNodoDerecho() {
        return nodoDerecho;
    }

    public void setNodoDerecho(Nodo nodoDerecho) {
        this.nodoDerecho = nodoDerecho;
    }

    // toString
    @Override
    public String toString() {
        return "Nodo [nodoIzquierdo=" + nodoIzquierdo + ", alumno=" + alumno + ", nodoDerecho=" + nodoDerecho + "]";
    }    
}
