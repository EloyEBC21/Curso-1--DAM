package Tema3.Arrays;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio8 {

    static Random rand = new Random();
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        int[] intArray = new int[20];
        int conrMSJ = 0;


        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = rand.nextInt(0, 11);
        }

        System.out.println("Introduce el primer valor a buscar:");
        int primValor = sc.nextInt();

        System.out.println("Introduce el segundo valor para reemplazarlo:");
        int secValor = sc.nextInt();


        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] == primValor) {
                intArray[i] = secValor;
                conrMSJ++;
            }
        }

        if (conrMSJ != 0) {
            System.out.println("Se han modificado: " + conrMSJ + " números.");
        } else {
            System.out.println("El " + primValor + " no ha sido generado en la lista.");
        }
        
    }
}