
package T6_A2_BarriosRomeroEduardoDaniel;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BynarySearch busqueda = new BynarySearch();

        int[] numeros = null;
        int opc;
        int dato;

        do {
            System.out.println("\n===== MENU DE BUSQUEDAS =====");
            System.out.println("""
            1.- Crear Vector
            2. Busqueda binaria
            3. Busqueda Hash
            4. Busqueda por interpolacion
            5. Mostrar vector
            6. Salir""");
            System.out.print("Selecciona una opcion: ");

            opc = sc.nextInt();

            switch (opc) {

                case 1:
                    numeros = busqueda.crearVector();

                    System.out.println("\nVector creado y ordenado correctamente.");
                    break;

                case 2:
                    if (numeros == null) {
                        System.out.println("Primero debes crear el vector.");
                        break;
                    }

                    System.out.print("Ingresa el numero que deseas buscar: ");
                    dato = sc.nextInt();

                    int resultado = busqueda.binarySearch(numeros, dato);

                    if (resultado != -1) {
                        System.out.println("Numero encontrado en la posicion: " + resultado);
                    } else {
                        System.out.println("Numero no encontrado.");
                    }

                    System.out.println("Machetazos: " + busqueda.getMachete());
                    break;

                case 3:
                    if (numeros == null) {
                        System.out.println("Primero debes crear el vector.");
                        break;
                    }

                    System.out.print("Ingresa el numero que deseas buscar: ");
                    dato = sc.nextInt();

                    resultado = busqueda.hashFunctionSearch(numeros, dato);

                    if (resultado != -1) {
                        System.out.println("Numero encontrado en la posicion: " + resultado);
                    } else {
                        System.out.println("Numero no encontrado.");
                    }
                    break;

                case 4:
                    if (numeros == null) {
                        System.out.println("Primero debes crear el vector.");
                        break;
                    }

                    System.out.print("Ingresa el numero que deseas buscar: ");
                    dato = sc.nextInt();

                    resultado = BynarySearch.interpolationSearch(numeros, dato);

                    if (resultado != -1) {
                        System.out.println("Numero encontrado en la posicion: " + resultado);
                    } else {
                        System.out.println("Numero no encontrado.");
                    }
                    break;

                case 5:
                    if (numeros == null) {
                        System.out.println("Primero debes crear el vector.");
                        break;
                    }

                    System.out.println("\n===== VECTOR ORDENADO =====");

                    for (int i = 0; i < numeros.length; i++) {
                        System.out.print(numeros[i] + " ");

                        if ((i + 1) % 10 == 0) {
                            System.out.println();
                        }
                    }
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opc != 6);

        sc.close();
    }
}

