package Tema4.metodosExternos;
import java.util.Arrays;
import java.util.Random;

public class Ejercicio5 {

    public static void imprimirArray(int[] array) {
        System.out.println("Array (tamaño " + array.length + "): " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            System.out.println("Posición " + i + ": " + array[i]);
        }
    }

    // Muta in-place el array referenciado; nextInt(30) + 1 genera valores en [1, 30]
    public static void rellenarArray(int[] array, Random random) {
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(30) + 1;
        }
    }

    public static void main(String[] args) {
        Random random = new Random();

        // nextInt(20) devuelve [0, 19] -> +1 da [1, 20]
        int tamanio = random.nextInt(20) + 1;
        int[] numeros = new int[tamanio];

        rellenarArray(numeros, random);
        imprimirArray(numeros);
    }
}
