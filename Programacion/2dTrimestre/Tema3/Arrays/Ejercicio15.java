package Tema3.Arrays;

import java.util.Random;

public class Ejercicio15 {

    static Random rand = new Random();

    public static void main(String[] args) {

        int[] tempDias = new int[10];

        int tempMax = -6;
        int tempMin = 42;

        int primDia = -1;

        for (int i = 0; i < tempDias.length; i++) {
            int temp = rand.nextInt(-5, 41);
            tempDias[i] = temp;

            if (temp > tempMax) {
                tempMax = temp;
            }
            if (temp < tempMin) {
                tempMin = temp;
            }

            if ((temp > 35 || temp < 0) && primDia == -1) {
                primDia = i;
            }
        }

        System.out.println("La temperatura más alta: " + tempMax);
        System.out.println("La temperatura más baja: " + tempMin);

        if (primDia == -1) {
            System.out.println("No ha habido ningún día con temperaturas extremas.");
        } else {
            System.out.println("El día " + (primDia + 1) + " fue el primer día con temperaturas extremas.");
        }
    }
}