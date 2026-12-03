package Tema3.Arrays;

public class Ejercicio1 {

    public static void main(String[] args) {

        int[] intArray = new int[12];
        intArray[0] = 39;
        intArray[1] = -2;
        intArray[4] = 0;
        intArray[6] = 14;
        intArray[8] = 5;
        intArray[9] = 120;

        for (int i = 0; i < intArray.length; i++) {
            System.out.println(i + ": " + intArray[i]);
        }

    }

}