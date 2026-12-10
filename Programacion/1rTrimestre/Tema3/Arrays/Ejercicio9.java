package Tema3.Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio9 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {

        int[] tempMin = new int[7];
        int[] tempMax = new int[7];
        String[] diaSemana = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sábado","Domingo"};

        for (int i = 0; i < diaSemana.length; i++) {
            System.out.println("Que temperatura mínima ha hecho el " + diaSemana[i] + "?: ");
            tempMin[i]=sc.nextInt();
            System.out.println("Y su temperatura máxmia?:");
            tempMax[i]=sc.nextInt();
            System.out.println();
        }

        for (int i = 0; i < diaSemana.length; i++) {
            System.out.print(diaSemana[i]+":    "+"\t"+"|");
            for (int j = tempMin[i]; j > 0; j--) {
                System.out.print("=");
            }
            for (int j = tempMax[i]; j > tempMin[i]; j--) {
                System.out.print("+");
            }
            System.out.println();
        }

        

    }
}