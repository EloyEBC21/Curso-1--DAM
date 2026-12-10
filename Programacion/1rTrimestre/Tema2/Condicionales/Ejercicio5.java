package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio5
 */
public class Ejercicio5 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce un año para saber si es/fue bisiesto");
        int ano = sc.nextInt();
        System.out.println();

        if (ano % 4 == 0) {
            System.out.println("El año " + ano + " es bisiesto");
        } else {
            System.out.println("El año " + ano + " NO es bisiesto");
        }
    }

}