package T4_A4_BarriosRomeroEduardoDaniel;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        GrafoMatriz matriz = new GrafoMatriz();
        GrafoAdcia listas = new GrafoAdcia();

        int opcion;

        do {

            System.out.println("\n========== TDA GRAFOS ==========");
            System.out.println("1.- Grafo mediante matriz de adyacencia");
            System.out.println("2.- Grafo mediante listas de adyacencia");
            System.out.println("3.- Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    menuMatriz(sc, matriz);
                    break;

                case 2:
                    menuListas(sc, listas);
                    break;

                case 3:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 3);

        sc.close();
    }

    // ---------- MENU MATRIZ ----------
    public static void menuMatriz(Scanner sc, GrafoMatriz g) {

        int opcion;
        String nombre, origen, destino;

        do {

            System.out.println("\n===== GRAFO MATRIZ =====");
            System.out.println("1.- Agregar vertice");
            System.out.println("2.- Agregar arco");
            System.out.println("3.- Eliminar arco");
            System.out.println("4.- Eliminar vertice");
            System.out.println("5.- Comprobar adyacencia");
            System.out.println("6.- Mostrar matriz");
            System.out.println("7.- Recorrido en anchura (BFS)");
            System.out.println("8.- Recorrido en profundidad (DFS)");
            System.out.println("9.- Regresar");
            System.out.print("Selecciona una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            try {

                switch (opcion) {

                    case 1:
                        System.out.print("Nombre del vertice: ");
                        nombre = sc.nextLine();

                        g.nuevoVertice(nombre);
                        break;

                    case 2:
                        System.out.print("Vertice origen: ");
                        origen = sc.nextLine();

                        System.out.print("Vertice destino: ");
                        destino = sc.nextLine();

                        g.nuevoArco(origen, destino);
                        System.out.println("Arco agregado");
                        break;

                    case 3:
                        System.out.print("Vertice origen: ");
                        origen = sc.nextLine();

                        System.out.print("Vertice destino: ");
                        destino = sc.nextLine();

                        g.borraArco(origen, destino);
                        System.out.println("Arco eliminado");
                        break;

                    case 4:
                        System.out.print("Vertice a eliminar: ");
                        nombre = sc.nextLine();

                        g.borraVertice(nombre);
                        System.out.println("Vertice eliminado");
                        break;

                    case 5:
                        System.out.print("Vertice origen: ");
                        origen = sc.nextLine();

                        System.out.print("Vertice destino: ");
                        destino = sc.nextLine();

                        if (g.adyacente(origen, destino)) {
                            System.out.println("Si existe adyacencia");
                        } else {
                            System.out.println("No existe adyacencia");
                        }
                        break;

                    case 6:
                        g.mostrarMatriz();
                        break;

                    case 7:
                        System.out.print("Vertice de partida: ");
                        origen = sc.nextLine();

                        System.out.print("Recorrido BFS: ");
                        RecorreGrafo.recorrerAnchura(g, origen);
                        break;

                    case 8:
                        System.out.print("Vertice de partida: ");
                        origen = sc.nextLine();

                        System.out.print("Recorrido DFS: ");
                        RecorreGrafo.recorrerProfundidad(g, origen);
                        break;

                    case 9:
                        break;

                    default:
                        System.out.println("Opcion no valida");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 9);
    }

    // ---------- MENU LISTAS ----------
    public static void menuListas(Scanner sc, GrafoAdcia g) {

        int opcion;
        String nombre, origen, destino;

        do {

            System.out.println("\n===== GRAFO LISTAS =====");
            System.out.println("1.- Agregar vertice");
            System.out.println("2.- Agregar arco");
            System.out.println("3.- Eliminar arco");
            System.out.println("4.- Eliminar vertice");
            System.out.println("5.- Comprobar adyacencia");
            System.out.println("6.- Mostrar listas");
            System.out.println("7.- Recorrido en anchura (BFS)");
            System.out.println("8.- Recorrido en profundidad (DFS)");
            System.out.println("9.- Regresar");
            System.out.print("Selecciona una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            try {

                switch (opcion) {

                    case 1:
                        System.out.print("Nombre del vertice: ");
                        nombre = sc.nextLine();

                        g.nuevoVertice(nombre);
                        break;

                    case 2:
                        System.out.print("Vertice origen: ");
                        origen = sc.nextLine();

                        System.out.print("Vertice destino: ");
                        destino = sc.nextLine();

                        g.nuevoArco(origen, destino);
                        System.out.println("Arco agregado");
                        break;

                    case 3:
                        System.out.print("Vertice origen: ");
                        origen = sc.nextLine();

                        System.out.print("Vertice destino: ");
                        destino = sc.nextLine();

                        g.borraArco(origen, destino);
                        System.out.println("Arco eliminado");
                        break;

                    case 4:
                        System.out.print("Vertice a eliminar: ");
                        nombre = sc.nextLine();

                        g.borraVertice(nombre);
                        System.out.println("Vertice eliminado");
                        break;

                    case 5:
                        System.out.print("Vertice origen: ");
                        origen = sc.nextLine();

                        System.out.print("Vertice destino: ");
                        destino = sc.nextLine();

                        if (g.adyacente(origen, destino)) {
                            System.out.println("Si existe adyacencia");
                        } else {
                            System.out.println("No existe adyacencia");
                        }
                        break;

                    case 6:
                        g.mostrarGrafo();
                        break;

                    case 7:
                        System.out.print("Vertice de partida: ");
                        origen = sc.nextLine();

                        System.out.print("Recorrido BFS: ");
                        RecorreGrafo.recorrerAnchura(g, origen);
                        break;

                    case 8:
                        System.out.print("Vertice de partida: ");
                        origen = sc.nextLine();

                        System.out.print("Recorrido DFS: ");
                        RecorreGrafo.recorrerProfundidad(g, origen);
                        break;

                    case 9:
                        break;

                    default:
                        System.out.println("Opcion no valida");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 9);
    }
}

