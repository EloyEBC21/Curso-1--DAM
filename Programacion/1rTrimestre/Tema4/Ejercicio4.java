package Tema4;

import java.util.Arrays;
import java.util.Random;

public class Ejercicio4 {

    // Imprime índice y valor de cada posición en una línea compacta
    public static void imprimirArray(int[] array) {
        System.out.println("Array (tamaño " + array.length + "): " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            System.out.println("Posición " + i + ": " + array[i]);
        }
    }

    public static void main(String[] args) {
        Random random = new Random();

        // nextInt(20) devuelve [0, 19] -> +1 da [1, 20]
        int tamanio = random.nextInt(20) + 1;
        int[] numeros = new int[tamanio];

        // nextInt(30) devuelve [0, 29] -> +1 da [1, 30]
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(30) + 1;
        }

        imprimirArray(numeros);
    }
}