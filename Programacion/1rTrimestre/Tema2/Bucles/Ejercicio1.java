package Tema2.Bucles;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    /* 11. Calcula el factorial */

    public static void main(String[] args) {
        System.out.print("Introduce un número entero para saber su factorial:");
        int num = sc.nextInt();
        int numTotal = 1;
        System.out.println();

        for (int i = num; i > 0; i--) {
            numTotal = numTotal * i;
        }

        System.out.println("El factorial de " + num + " es: " + numTotal);
    }

}