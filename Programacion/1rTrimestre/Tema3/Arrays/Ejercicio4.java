package Tema3.Arrays;

import java.util.*;

public class Ejercicio4 {

    static Random rand = new Random();

    public static void main(String[] args) {
        int intRand = rand.nextInt(0, 41);

        int[] intArray = new int[20];
        int[] intArray2 = new int[20];
        int[] intArray3 = new int[20];

        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = intRand;
            intRand = rand.nextInt(0, 41);
            intArray2[i] = Math.powExact(intArray[i], 2);
            intArray3[i] = Math.powExact(intArray[i], 3);
        }

        for (int i = 0; i < intArray3.length; i++) {
            System.out.print(" " + intArray[i] + " |");   
        }
        System.out.println();
        System.out.println("------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < intArray3.length; i++) {
            System.out.print(" " + intArray2[i] + " |");
        }
        System.out.println();
        for (int i = 0; i < intArray3.length; i++) {
            System.out.print(" " + intArray3[i] + " |");
        }

    }

}