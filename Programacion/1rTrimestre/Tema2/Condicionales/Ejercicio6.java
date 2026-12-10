package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio6
 */
public class Ejercicio6 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce la vel. Maxima de la via.");
        int velMax = sc.nextInt();
        System.out.println();

        System.out.println("Introduce la vel. a la que te desplazabas sobre la via.");
        int velUsuario = sc.nextInt();
        System.out.println();

        if (velUsuario <= (velMax + 30) && velUsuario >= (velMax + 21)) {
            System.out.println("-2 puntos.");
        } else if (velUsuario <= (velMax + 31) && velUsuario >= (velMax + 40)) {
            System.out.println("-3 puntos.");
        } else if (velUsuario > (velMax + 40)) {
            if (velUsuario > (velMax * 1.5)) {
                System.out.println("-6 puntos");
            } else {
                System.out.println("-4 puntos");
            }
        }

    }
}