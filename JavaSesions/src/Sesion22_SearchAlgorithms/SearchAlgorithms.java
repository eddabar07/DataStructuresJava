package Sesion22_SearchAlgorithms;

class AlgoritmosDeBusqueda{
    private int machetazos = 0;

    public int binarySearch(int[] numeros, int dato){
        int inicio = 0;
        int tamFinal = numeros.length - 1;
        int middle = 0;

        while (inicio <= tamFinal){
            middle = (inicio + tamFinal) / 2;
            machetazos++;

            if (numeros[middle] == dato){
                return middle;
            } else if (numeros[middle] > dato){
                tamFinal = middle - 1;
            } else {
                inicio = middle + 1;
            }
        }
        return -1;
    }

    public int getMachete(){
        return machetazos;
    }

    public int hashFunctionSearch(int[] array, int dataFind){
        int size = array.length;

        int capacity = size * 2 + 1;
        int[] hashTable = new int[capacity];
        int[] positions = new int[capacity];

        for (int i = 0; i < capacity; i++){
            hashTable[i] = -1;
        }

        for (int i = 0; i < size; i++){
            int position2 = array[i] % capacity; // HashFunction

            while (hashTable[position2] != -1){
                if (hashTable[position2] == array[i]){
                    break;
                }

                // Sondeo lineal
                position2 = (position2 + 1) % capacity;
            }
            
            if (hashTable[position2] == -1){
                hashTable[position2] = array[i];
                positions[position2] = i;
            }
        }

        int position = dataFind % capacity;
        int inicio = position;

        while (hashTable[position] != -1) {
            if (hashTable[position] == dataFind){
                return positions[position];
            }

            position = (position + 1) % capacity;

            if (position ==  inicio){
                break;
            }
        }
        return -1;
    }
}

public class SearchAlgorithms{
    public static void main(String[] args) {
        AlgoritmosDeBusqueda algs = new AlgoritmosDeBusqueda();

        System.out.println("========== ALGORITMOS DE BUSQUEDA ==========");

        System.out.println("---------- Busqueda Binaria ----------");
        int[] numPiloto = {3, 5, 7, 11, 12, 16, 22, 33, 44, 55};
        long tInicio = System.nanoTime();
        int pos = algs.binarySearch(numPiloto, 11);
        long tFin = System.nanoTime();
        System.out.println("Tiempo de ejecucion: " + (tFin - tInicio));
        System.out.println("Dato encontrado en la posicion: " + pos);
        System.out.println("Cantidad de partidas del arreglo: " + algs.getMachete());

        System.out.println("---------- Busqueda por Tablas Hash ----------");
        int[] numPiloto2 = {3, 5, 7, 11, 12, 16, 22, 33, 44, 55};
        long tInicio2 = System.nanoTime();
        int pos2 = algs.hashFunctionSearch(numPiloto2, 11);
        long tFin2 = System.nanoTime();
        System.out.println("Tiempo de ejecucion: " + (tFin2 - tInicio2));
        System.out.println("Dato encontrado en la posicion: " + pos2);
    }
}
