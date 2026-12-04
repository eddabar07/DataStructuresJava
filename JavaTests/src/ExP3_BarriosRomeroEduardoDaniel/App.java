package ExP3_BarriosRomeroEduardoDaniel;

import java.util.Scanner;

public class App{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Objetos
        BinarySearchTree arbol = new BinarySearchTree();
        AnalisisDeDatos analisis = new AnalisisDeDatos();

        int cantidadAlumnos;

        System.out.println("===== SISTEMA DE ALUMNOS =====");

        // Solicitar cantidad de alumnos
        System.out.print("Cuantos alumnos desea ingresar: ");
        cantidadAlumnos = Integer.parseInt(sc.nextLine());

        // Capturar informacion de los alumnos
        for (int i = 0; i < cantidadAlumnos; i++) {

            System.out.println("\n===== ALUMNO " + (i + 1) + " =====");

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            int cantidadCalificaciones;

            do {
                System.out.print("Cantidad de calificaciones semestrales: ");
                cantidadCalificaciones = Integer.parseInt(sc.nextLine());

                if (cantidadCalificaciones <= 0) {
                    System.out.println("Debe ingresar al menos una calificacion.");
                }

            } while (cantidadCalificaciones <= 0);

            int[] calSemestrales = new int[cantidadCalificaciones];

            int suma = 0;

            // Capturar calificaciones
            for (int j = 0; j < cantidadCalificaciones; j++) {

                System.out.print("Calificacion " + (j + 1) + ": ");

                calSemestrales[j] = Integer.parseInt(sc.nextLine());

                suma += calSemestrales[j];
            }

            // Calcular promedio
            double promSemestral = (double) suma / cantidadCalificaciones;

            // Crear objeto Alumno
            Alumno alumno = new Alumno(
                    nombre,
                    edad,
                    calSemestrales,
                    promSemestral
            );

            // Insertar alumno en el arbol
            arbol.insertarAlumno(alumno);

            System.out.println("\nAlumno registrado correctamente.");
            System.out.printf("Promedio semestral: %.2f%n", promSemestral);
        }

        int opcion;

        // Menu principal
        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Mostrar informacion de todos los alumnos");
            System.out.println("2. Mostrar alumnos por promedio");
            System.out.println("3. Mostrar alumnos por rango de promedio");
            System.out.println("4. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:

                    System.out.println("\n===== INFORMACION DE ALUMNOS =====");

                    analisis.mostrarInformacion(arbol.getRaiz());

                    break;

                case 2:

                    System.out.print("Ingrese el promedio que desea buscar: ");

                    double promedio = Double.parseDouble(sc.nextLine());

                    System.out.println("\n===== RESULTADOS =====");

                    if (!analisis.mostrarPorPromedio(arbol.getRaiz(), promedio)) {
                        System.out.println("No se encontraron alumnos con ese promedio.");
                    }

                    break;

                case 3:

                    System.out.print("Ingrese el promedio minimo: ");
                    double minimo = Double.parseDouble(sc.nextLine());

                    System.out.print("Ingrese el promedio maximo: ");
                    double maximo = Double.parseDouble(sc.nextLine());

                    if (minimo > maximo) {

                        System.out.println("El rango ingresado no es valido.");

                    } else {

                        System.out.println("\n===== RESULTADOS =====");

                        if (!analisis.mostrarPorRango(arbol.getRaiz(), minimo, maximo)) {
                            System.out.println("No se encontraron alumnos dentro de ese rango.");
                        }
                    }

                    break;

                case 4:

                    System.out.println("Saliendo del programa...");

                    break;

                default:

                    System.out.println("Opcion no valida.");

                    break;
            }

        } while (opcion != 4);

        sc.close();
    }
}