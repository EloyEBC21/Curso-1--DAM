package Tema3.Arrays;

import java.util.*;

public class Ejercicio7 {

    static Random rand = new Random();

    public static void main(String[] args) {
        int intRand = rand.nextInt(0, 41);
        int cont = 0;

        int[] intArray = new int[20];
        int auxilio=0;

        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = intRand;
            intRand = rand.nextInt(1, 21);
        }

        for (int i = 0; i < intArray.length; i++) {
            System.out.print(intArray[i] + ",");
        }

        System.out.println();

        for (int i = intArray.length; i > Math.floor(intArray.length/2); i--) {
            auxilio=intArray[cont];
            intArray[cont]=intArray[i-1];
            intArray[i-1]=auxilio;
            cont++;
        }

        for (int i = 0; i < intArray.length; i++) {
            System.out.print(intArray[i] + ",");
        }

    }

}