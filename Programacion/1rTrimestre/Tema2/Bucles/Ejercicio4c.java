package Tema2.Bucles;

import java.util.*;

public class Ejercicio4c {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        /* 18. Suma los 100 siguientes números */

        int num = 0;
        int contado = 0;
        int numTotal = 0;

        do {
            System.out.println("Introduce un número entero:");
            num = sc.nextInt();
            contado++;
            numTotal+=num;

        } while (contado != 100);
        System.out.println("La suma de todos los numero introducidos es: " + numTotal);
    }

}