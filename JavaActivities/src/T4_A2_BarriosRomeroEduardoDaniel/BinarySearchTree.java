package T4_A2_BarriosRomeroEduardoDaniel;

public class BinarySearchTree {
    
// Declaración de variables
TreeNode raiz;
    // 1.- Crear
    public BinarySearchTree(){
        raiz = null;
    }

    // 2.- Insertar
    public void insertarNodo(int dato){
        // Declaración de variables
        TreeNode nuevoNodo = new TreeNode(dato);

        if (raiz == null){ // Árbol vacío
            raiz = nuevoNodo;
        }
        else{ // Árbol no vacío

            // Declaración de nodos auxiliares
            TreeNode nodoPadre;
            TreeNode nodoActual = raiz;

            while (nodoActual != null){
                nodoPadre = nodoActual;

                if(dato <= nodoActual.getDato()){ // Subárbol izquierdo
                    nodoActual = nodoActual.getNodoIzquierdo();
                    if(nodoActual == null){
                        nodoPadre.setNodoIzquierdo(nuevoNodo);
                    }
                }else{ // Subárbol derecho
                    nodoActual = nodoActual.getNodoDerecho();
                    if(nodoActual == null){
                        nodoPadre.setNodoDerecho(nuevoNodo);
                    }
                }
            }
        }
    }

    // ---------- Recorridos del árbol ----------
    public void recorridoPreorden(TreeNode raiz){ // R-I-D
        if (!(raiz == null)){
            System.out.println(raiz.getDato());
            recorridoPreorden(raiz.getNodoIzquierdo());
            recorridoPreorden(raiz.getNodoDerecho());
        }
    }

    public void recorridoOrden(TreeNode raiz){ // I-R-D
        if (!(raiz == null)){
            recorridoOrden(raiz.getNodoIzquierdo());
            System.out.println(raiz.getDato());
            recorridoOrden(raiz.getNodoDerecho());
        }
    }

    public void recorridoPostorden(TreeNode raiz){ // I-D-R
        if (!(raiz == null)){
            recorridoPostorden(raiz.getNodoIzquierdo());
            recorridoPostorden(raiz.getNodoDerecho());
            System.out.println(raiz.getDato());
        }
    }

    // ---------- Reemplazar nodo ----------
    public TreeNode reemplazar(TreeNode nodo){
        TreeNode padreReemplazo = nodo;
        TreeNode reemplazo = nodo;
        TreeNode auxiliar = nodo.getNodoDerecho();

        while(auxiliar != null){
            padreReemplazo = reemplazo;
            reemplazo = auxiliar;
            auxiliar = auxiliar.getNodoIzquierdo();
        }

        if(reemplazo != nodo.getNodoDerecho()){
            padreReemplazo.setNodoIzquierdo(reemplazo.getNodoDerecho());
            reemplazo.setNodoDerecho(nodo.getNodoDerecho());
        }

        return reemplazo;
    }

    // 3.- Eliminar
    public boolean eliminarElemento(int dato) {

        if(!(raiz == null)) {

            TreeNode anterior = raiz;
            TreeNode auxiliar = raiz;
            String ladoArbol = "";

            // Proceso de búsqueda
            while(auxiliar.getDato() != dato){
                anterior = auxiliar;

                if(dato <= auxiliar.getDato()){ // Izquierda
                    auxiliar = auxiliar.getNodoIzquierdo();
                    ladoArbol = "IZQ";
                }else{ // Derecha
                    auxiliar = auxiliar.getNodoDerecho();
                    ladoArbol = "DER";
                }

                if(auxiliar == null){
                    System.out.println("\n" + dato + " buscado y no encontrado");
                    return false;
                }
            }

            System.out.println("\n" + dato + " encontrado");

            // Proceso de eliminación (se encontró el dato)

            // Escenario 1: El nodo a eliminar es una HOJA
            if(auxiliar.getNodoIzquierdo() == null && auxiliar.getNodoDerecho() == null){ // Verificar si es hoja
                if(auxiliar == raiz)
                    raiz = null;
                else if(ladoArbol.equals("IZQ"))
                    anterior.setNodoIzquierdo(null);
                else
                    anterior.setNodoDerecho(null);

            }else if(auxiliar.getNodoIzquierdo() == null){ // Verificar si tiene un solo hijo derecho
                if(auxiliar == raiz)
                    raiz = auxiliar.getNodoDerecho();
                else if(ladoArbol.equals("IZQ"))
                    anterior.setNodoIzquierdo(auxiliar.getNodoDerecho());
                else
                    anterior.setNodoDerecho(auxiliar.getNodoDerecho());

            }else if(auxiliar.getNodoDerecho() == null){ // Verificar si tiene un solo hijo izquierdo
                if(auxiliar == raiz)
                    raiz = auxiliar.getNodoIzquierdo();
                else if(ladoArbol.equals("IZQ"))
                    anterior.setNodoIzquierdo(auxiliar.getNodoIzquierdo());
                else
                    anterior.setNodoDerecho(auxiliar.getNodoIzquierdo());

            }else{ // De lo contrario, tiene DOS HIJOS
                TreeNode reemplazo = reemplazar(auxiliar);

                if(auxiliar == raiz)
                    raiz = reemplazo;
                else if(ladoArbol.equals("IZQ"))
                    anterior.setNodoIzquierdo(reemplazo);
                else
                    anterior.setNodoDerecho(reemplazo);

                reemplazo.setNodoIzquierdo(auxiliar.getNodoIzquierdo());
            }

            System.out.println("\n Eliminando.....");

            return true;
        }else{
            System.out.println("\n Árbol vacío");
            return false;
        }
    }

    // Buscar dato menor
    public void buscarDatoMenor(){
        if(raiz == null){
            System.out.println("Arbol vacio");
        }else{
            TreeNode auxiliar = raiz;

            while(auxiliar.getNodoIzquierdo() != null){
                auxiliar = auxiliar.getNodoIzquierdo();
            }

            System.out.println("\nEl dato menor es: " + auxiliar.getDato());
        }
    }

    // Buscar dato mayor
    public void buscarDatoMayor(){
        if(raiz == null){
            System.out.println("\nArbol vacio");
        }else{
            TreeNode auxiliar = raiz;

            while(auxiliar.getNodoDerecho() != null){
                auxiliar = auxiliar.getNodoDerecho();
            }

            System.out.println("\nEl dato mayor es: " + auxiliar.getDato());
        }
    }
}
