package Tema3.Arrays;

import java.util.*;

public class Ejercicio11 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        int[] diaUsu = new int[7];
        int media = 0;
        int diasMas = 0;

        for (int i = 0; i < 7; i++) {
            System.out.println("Introduce la temperatura que ha hecho hoy:");
            diaUsu[i] = sc.nextInt();
            media+=diaUsu[i];
        }
        media/=diaUsu.length;
        for (int i = 0; i < diaUsu.length; i++) {
            if (diaUsu[i]>media && diaUsu[i]!=media) {
                diasMas++;
            }
        }
        for (int i = 0; i < diaUsu.length; i++) {
            System.out.print(diaUsu[i] + "º ");
        }
        System.out.println();
        System.out.println("La media de temp. es: " + media);
        System.out.println("Han abido: " + diasMas + " mas calurosos que la media");
        

    }

}