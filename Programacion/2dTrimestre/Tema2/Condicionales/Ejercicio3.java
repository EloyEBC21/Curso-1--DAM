package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio3
 */
public class Ejercicio3 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce un número entero para saber si es divisible por 2 y 3");
        int numero = sc.nextInt();

        if (numero % 2 == 0 && numero % 3 == 0) {
            System.out.println("El número: " + numero + " es divisible entre 2 y 3.");
        } else if (numero % 2 == 0 && numero % 3 != 0) {
            System.out.println("El número: " + numero + " es divisible entre 2.");
        } else if (numero % 2 != 0 && numero % 3 == 0) {
            System.out.println("El número: " + numero + " es divisible entre 3.");
        } else {
            System.out.println("El número: " + numero + " NO es divisible entre 2 y 3.");
        }
    }
}