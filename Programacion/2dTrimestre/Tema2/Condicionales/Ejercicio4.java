package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio4
 */
public class Ejercicio4 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce la nota del alumn@:");
        int nota = sc.nextInt();
        System.out.println();

        if (nota >= 9) {
            System.out.println("Excelente");
        } else if (nota >= 6) {
            System.out.println("Notable");
        } else if (nota >= 5) {
            System.out.println("Bien");
        } else if (nota >= 3) {
            System.out.println("Insuficiente");
        } else if (nota >= 0) {
            System.out.println("Muy Insuficiente");
        }
    }
}