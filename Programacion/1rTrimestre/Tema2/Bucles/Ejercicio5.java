package Tema2.Bucles;

import java.util.*;

public class Ejercicio5 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        /* 19. Dame 5 estrellas */

        int valoraciones = 0;
        int valoracion;
        int valoracionPositiva = 0;
        int valoracionNeutra = 0;
        int valoracionesNegativas = 0;
        int valoracionMuyNegativa = 0;
        
        System.out.println("La valoración tiene que ser entre 5 y -5");

        while (valoraciones != 5) {
            System.out.println("Introduce la valoración del tecnic@ porfavor");
            valoracion = sc.nextInt();
            if (valoracion < -5 || valoracion > 5) {
                System.out.println("Porfavor, introduce un número valido como se te ha enseñado en el enunciado.");
            } else if (valoracion <= 0) {
                valoracionesNegativas++;
                valoraciones++;
            } else if (valoracion > 0) {
                valoraciones++;
                valoracionPositiva++;
            }
            if (valoracion == 0) {
                valoracionNeutra++;
                valoraciones++;
            }
            if (valoracion == -5) {
                valoracionMuyNegativa++;
            }
        }
        if (valoracionMuyNegativa != 0) {
            System.out.println("Revisión urgente necesaria");
        }
        if (valoracionesNegativas == 0) {
            System.out.println("¡Excelente!");
        }
        System.out.println("El/la tecnic@ ha tenido: " + valoracionPositiva + " positivas.");
        System.out.println("El/la tecnic@ ha tenido: " + valoracionNeutra + " neutras.");
        System.out.println("El/la tecnic@ ha tenido: " + valoracionesNegativas + " negativas.");

    }

}