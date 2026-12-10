// Archivo: FuncionesExternas.java
package Tema4.funcionesExternas;

import java.util.Arrays;
import java.util.Random;

import Tema4.metodosExternos.Ejercicio5;

public class FuncionesExternas {

    public static int contarCaracter(String texto, char objetivo) {
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == objetivo) {
                contador++;
            }
        }

        return contador;
    }

    public static void imprimirArray(int[] array) {
        System.out.println("Array (tamaño " + array.length + "): " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            System.out.println("Posición " + i + ": " + array[i]);
        }
    }

    public static void imprimirArray(double[] array) {
        System.out.println("Array (tamaño " + array.length + "): " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            System.out.println("Posición " + i + ": " + array[i]);
        }
    }

    public static void rellenarArrayDouble(double[] array, Random random) {
        for (int i = 0; i < array.length; i++) {
            array[i] = 1.0 + random.nextDouble() * 9.0;
        }
    }

    public static int buscarString(String[] array, String objetivo) {
        if (array == null || objetivo == null) {
            return -1;
        }

        for (int i = 0; i < array.length; i++) {
            if (objetivo.equals(array[i])) {
                return i;
            }
        }

        return -1;
    }

    // Delega cada fila (int[]) a ArraysAleatorios.rellenarArray; soporta filas irregulares
    public static void rellenarMatriz(int[][] matriz, Random random) {
        if (matriz == null) {
            return;
        }

        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] != null) {
                Ejercicio5.rellenarArray(matriz[i], random);
            }
        }
    }
}