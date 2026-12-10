package Tema2.Bucles;

import java.util.*;

public class Ejercicio2a {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        /* 13. Dime la primera Cifra (la de la izquierda) */
            
        System.out.println("Introduce un número para adivinar su primer dígito");
        double numero = sc.nextDouble();
        System.out.println();

        do {
            if (numero>9) {
                numero=numero/10;
            }
        } while (numero>9);

        System.out.println("El primer dígito es: " + Math.floor(numero));

        /*
        hay un caso que si el resultado tiene muchos n,99999... obliga que aumente el numero. 
        */

    }

}