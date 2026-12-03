package Tema3.Arrays;

import java.util.*;

public class Ejercicio3 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        
        double[] dArray = new double[10];

        for (int i = 0; i < dArray.length; i++) {
            System.out.println("Introduce un numero que desees: ("+ (i+1) + " de 10)");
            dArray[i]=sc.nextDouble();
        }

        for (int i = dArray.length-1; i > 0; i--) {
            System.out.println(dArray[i]);
        }

    }
}