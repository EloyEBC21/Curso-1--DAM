package Tema2.Bucles;

public class Ejercicio2 {

    public static void main(String[] args) {

        /* 12. Par e impar por separado */

        int numPar = 0;
        int numImpar = 0;

        for (int i = 100; i <= 200; i++) {
            if (i % 2 == 0) {
                numPar += i;
            } else {
                numImpar += i;
            }
        }

        System.out.println("Total par: " + numPar);
        System.out.println();
        System.out.println("Total Impar: " + numImpar);

    }

}