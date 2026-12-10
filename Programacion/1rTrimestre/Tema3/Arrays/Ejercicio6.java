package Tema3.Arrays;

import java.util.*;

public class Ejercicio6 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        
        int[] dArray = new int[10];

        for (int i = 0; i < dArray.length; i++) {
            System.out.println("Introduce un numero que desees: ("+ (i+1) + " de 10)");
            dArray[i]=sc.nextInt();
        }

        int auxilio = dArray[9];

        dArray[9]=dArray[0];
        dArray[0]=dArray[1];
        dArray[1]=dArray[2];
        dArray[2]=dArray[3];
        dArray[3]=dArray[4];
        dArray[4]=dArray[5];
        dArray[5]=dArray[6];
        dArray[6]=dArray[7];
        dArray[7]=dArray[8];
        dArray[8]=auxilio;

        
        for (int i = 0; i < dArray.length; i++) {
            System.out.println(dArray[i]);
        }

    }
}