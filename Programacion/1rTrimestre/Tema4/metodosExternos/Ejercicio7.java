package Tema4.metodosExternos;

import java.util.Random;
import java.util.Scanner;

import Tema4.funcionesExternas.FuncionesExternas;

public class Ejercicio7 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Introduce el tamaño del array: ");
        int tamanio = scanner.nextInt();

        // Evita NegativeArraySizeException si el usuario introduce un tamaño menor que 1
        if (tamanio <= 0) {
            System.out.println("El tamaño debe ser mayor que 0.");
        } else {
            double[] numeros = new double[tamanio];
            FuncionesExternas.rellenarArrayDouble(numeros, random);
            FuncionesExternas.imprimirArray(numeros);
        }

        scanner.close();
    }

}
