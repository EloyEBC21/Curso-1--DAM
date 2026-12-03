package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio9
 */
public class Ejercicio9b {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.print("Introduce el color del 1r cable:");
        String c1 = sc.nextLine();
        System.out.println();
        
        System.out.print("Introduce el color del 2o cable:");
        String c2 = sc.nextLine();
        System.out.println();

        System.out.print("Introduce el color del 3r cable:");
        String c3 = sc.nextLine();
        System.out.println();

        System.out.print("Introduce el color del 4o cable:");
        String c4 = sc.nextLine();
        System.out.println();

        System.out.print("Introduce el color del 5o cable:");
        String c5 = sc.nextLine();
        System.out.println();

        System.out.print("Introduce el color del 6o cable:");
        String c6 = sc.nextLine();
        System.out.println();

        System.out.println("Introduce el Color que quiere consultar para saber cuantos cables hay de dicho color:");
        String color = sc.nextLine();
        System.out.println();

        int contador=0;

        if (c1.equalsIgnoreCase(color)) {
            contador++;
        }

        if (c2.equalsIgnoreCase(color)) {
            contador++;
        }

        if (c3.equalsIgnoreCase(color)) {
            contador++;
        }

        if (c4.equalsIgnoreCase(color)) {
            contador++;
        }

        if (c5.equalsIgnoreCase(color)) {
            contador++;
        }

        if (c6.equalsIgnoreCase(color)) {
            contador++;
        }

        System.out.println("Hay un total de: " + contador + " de cables color " + color);

    }

}