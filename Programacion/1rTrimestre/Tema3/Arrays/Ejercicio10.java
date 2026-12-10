package Tema3.Arrays;

import java.util.*;

public class Ejercicio10 {

    static Random rand = new Random();

    public static void main(String[] args) {

        int[] arrayRand = new int[20];
        int cont = 0;
        int aux = 0;
        int ayuda = 0;

        for (int i = 0; i < arrayRand.length; i++) {
            /* Rellenamos la array con los números */
            arrayRand[i] = rand.nextInt(0, 101);
        }

        for (int i : arrayRand) {
            /* Enseñamos la array sin ordenar */
            System.out.print(i + ", ");
        }
        System.out.println();

        int primerImpar = 0;
        boolean impar = false;
        while (primerImpar < arrayRand.length && !impar) {
            /*
             * Recorremos el inicio de la array hasta posicionarse en el primer impár del
             * array
             */
            if (arrayRand[primerImpar] % 2 == 1) {
                cont = primerImpar;
                aux = primerImpar;
                impar = true;
            }
            primerImpar++;
        }

        if (primerImpar == arrayRand.length) {
            /* Caso que no haya impares */
            System.out.println("No habia impares");
        } else {
            while (aux != arrayRand.length) {
                /* Mientras que axuiliar sea distinto que arrayRand.length */
                if ((arrayRand[cont] % 2 != 0) && (arrayRand[aux] % 2 == 0)) {
                    /* Si arrayRand[cont] es impar y arrayRand[aux] par */
                    /* Cambiaremos estos números */
                    ayuda = arrayRand[cont];
                    arrayRand[cont] = arrayRand[aux];
                    arrayRand[aux] = ayuda;
                    cont++;
                    System.out.println();
                } else {
                    /* Caso que ambos sean pares entonces mira un "número" mas adelante */
                    aux++;
                }
            }
        }

        for (int i : arrayRand) {
            /* Enseñamos la array sin ordenar */
            System.out.print(i + ", ");
        }

    }
}