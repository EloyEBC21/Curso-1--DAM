package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio1
 */
public class Ejercicio1 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce el primer número:");
        double numero = sc.nextDouble();
        System.out.println("Introduce el segundo número:");
        double numeroDos = sc.nextDouble();

        if (numero > numeroDos) {
            System.out.println(numero + " es mayor que " + numeroDos);
        } else if (numero < numeroDos) {
            System.out.println(numero + " es menor que " + numeroDos);
        } else {
            System.out.println(numero + " es igual que " + numeroDos);
        }
    }
}