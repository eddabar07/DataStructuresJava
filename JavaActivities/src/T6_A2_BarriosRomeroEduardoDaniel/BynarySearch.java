package T6_A2_BarriosRomeroEduardoDaniel;

import java.util.Random;

public class BynarySearch{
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

    public static int interpolationSearch(int[] A, int target) {
        if (A == null || A.length == 0) {
            return -1;
        }

        int left = 0;
        int right = A.length - 1;

        while (left <= right &&
            target >= A[left] &&
            target <= A[right]) {

            if (A[left] == A[right]) {
                return A[left] == target ? left : -1;
            }

            int mid = left + (int)(
                ((long)(target - A[left]) * (right - left))
                / (A[right] - A[left])
            );

            if (A[mid] == target) {
                return mid;
            } else if (target < A[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return -1;
    }

    public int[] crearVector(){
        // Objeto Random
        Random random = new Random();

        // Crear el vector
        int[] numeros = new int[100];

        // Llenar vector
        for (int i = 0; i < numeros.length; i++){
            numeros[i] = random.nextInt(101);
        }

        // ordenar vector
        int salto = numeros.length / 2;
        while(salto > 0){
            for(int i = salto; i < numeros.length; i++){
                int aux = numeros[i];
                int j = i;
                while (j >= salto && numeros[j - salto] > aux) {
                    numeros[j] = numeros[j - salto];
                    j = j - salto;
                }
                numeros[j] = aux;
            }
            salto = salto / 2;
        }

        // Devolver vector ordenado
        return numeros;
    }
}