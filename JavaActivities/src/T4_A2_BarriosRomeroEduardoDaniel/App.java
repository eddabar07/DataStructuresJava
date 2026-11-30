package T4_A2_BarriosRomeroEduardoDaniel;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        // Declaracion de variables
        Scanner sc = new Scanner(System.in);
        BinarySearchTree arbol = new BinarySearchTree();
        int opcion, dato;

        do{
            System.out.println("\n----- MENU ARBOL BINARIO -----");
            System.out.println("1.- Insertar dato");
            System.out.println("2.- Recorrido Preorden");
            System.out.println("3.- Recorrido Orden");
            System.out.println("4.- Recorrido Postorden");
            System.out.println("5.- Eliminar dato");
            System.out.println("6.- Buscar dato menor");
            System.out.println("7.- Buscar dato mayor");
            System.out.println("8.- Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = sc.nextInt();

            switch(opcion){

                case 1:
                    System.out.print("\nIngresa el dato a insertar: ");
                    dato = sc.nextInt();
                    arbol.insertarNodo(dato);
                    System.out.println("Dato insertado correctamente");
                    break;

                case 2:
                    System.out.println("\nRecorrido Preorden:");
                    arbol.recorridoPreorden(arbol.raiz);
                    break;

                case 3:
                    System.out.println("\nRecorrido Orden:");
                    arbol.recorridoOrden(arbol.raiz);
                    break;

                case 4:
                    System.out.println("\nRecorrido Postorden:");
                    arbol.recorridoPostorden(arbol.raiz);
                    break;

                case 5:
                    System.out.print("\nIngresa el dato a eliminar: ");
                    dato = sc.nextInt();
                    arbol.eliminarElemento(dato);
                    break;

                case 6:
                    arbol.buscarDatoMenor();
                    break;

                case 7:
                    arbol.buscarDatoMayor();
                    break;

                case 8:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpcion no valida");
            }

        }while(opcion != 8);

        sc.close();
    }
}
