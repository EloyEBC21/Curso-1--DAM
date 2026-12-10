package Tema2.Bucles;

import java.util.*;

public class Ejercicio4 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        /* 15. Números en bucle */

        int num = 0;
        int contado = 0;
        int numPosi = 0;
        int numMedia = 0;

        do {
            System.out.println("Introduce un número entero:");
            num = sc.nextInt();
            contado++;
            numMedia+=num;
            if (num > 0) {
                numPosi++;
            }

        } while (num != 0);
        System.out.println("Han habido un total de: " + numPosi + " numeros positivos." + "\n" +
                           "Se han leido un total de: " + contado + " numeros." + "\n" +
                           "La media de todos los numero introducidos es: " + (numMedia/contado));
    }

}