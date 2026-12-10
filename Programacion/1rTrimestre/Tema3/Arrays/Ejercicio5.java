package Tema3.Arrays;

import java.util.*;

public class Ejercicio5 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        
        int[] dArray = new int[8];

        for (int i = 0; i < dArray.length; i++) {
            System.out.println("\n" + "Introduce un numero que desees: ("+ (i+1) + " de 8)");
            dArray[i]=sc.nextInt();
        }

        for (int i = 0; i < dArray.length; i++) {
            if (dArray[i]%2==0) {
                System.out.println(dArray[i] + " es par");
            } else {
                System.out.println(dArray[i] + " es impar");
            }
        }

    }
}