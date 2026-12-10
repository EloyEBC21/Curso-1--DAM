package Tema2.Bucles;

import java.util.*;

public class Ejercicio4a {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        /* 16. Cuenta las cifras */

        System.out.println("Introduce un número entero para saber su número de cífras");
        int numero = sc.nextInt();
        System.out.println();
        int contador = 1;

        do {
            if (numero>=10) {
                numero=numero/10;
                contador++;
            }
        } while (numero>10);

        System.out.println("Tiene un total de: " + contador + " dígitos.");

    }
}