package ExP3_BarriosRomeroEduardoDaniel;

public class BinarySearchTree {
    // Objeto Nodo
    Nodo raiz;

    // Crear arbol
    public BinarySearchTree(){
        raiz = null;
    }

    // Insertar Alumno
    public void insertarAlumno(Alumno alumno){
        // Objeto Nodo
        Nodo nuevoNodo = new Nodo(alumno);

        // Validar si el nodo esta vacio
        if (raiz == null){
            raiz  = nuevoNodo;
        } else{
            Nodo nodoPadre;
            Nodo nodoActual = raiz;

            while (nodoActual != null){
                nodoPadre = nodoActual;

                if (alumno.getPromSemestral() <= nodoActual.getAlumno().getPromSemestral()){
                    nodoActual = nodoActual.getnodoIzquierdo();
                    if (nodoActual == null){
                        nodoPadre.setnodoIzquierdo(nuevoNodo);
                    }
                } else{
                    nodoActual = nodoActual.getNodoDerecho();
                    if (nodoActual == null){
                        nodoPadre.setNodoDerecho(nuevoNodo);
                    }
                }
            }
        }
    }

    //Obtener la raiz del arbol
    public Nodo getRaiz(){
            return raiz;
        }
}
