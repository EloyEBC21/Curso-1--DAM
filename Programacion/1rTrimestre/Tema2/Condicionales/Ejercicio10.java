package Tema2.Condicionales;

import java.util.*;

public class Ejercicio10 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce que Orientación tenga la pirámide que imprima: \n" +
                "Ej: arriba, abajo, izquierda, derecha.");
        String orient = sc.nextLine().toLowerCase();
        System.out.println();

        System.out.println("Introduce un tipo de carácter con la que se rellene la pirámide:");
        String relleno = sc.next();
        System.out.println();

        switch (orient) {
            case "arriba":
                System.out.println("    " + relleno + "\n" +
                        "   " + relleno + relleno + relleno + "\n" +
                        "  " + relleno + relleno + relleno + relleno + relleno + "\n");
                break;
            case "abajo":
                System.out.println("  " + relleno + relleno + relleno + relleno + relleno + "\n" +
                        "   " + relleno + relleno + relleno + "\n" +
                        "    " + relleno + "\n");
                break;

            case "izquierda":
                System.out.println("  " + relleno + "\n" +
                        " " + relleno + relleno + "\n" +
                        relleno + relleno + relleno + "\n" +
                        " " + relleno + relleno + "\n" +
                        "  " + relleno + "\n");
                break;

            case "derecha":
                System.out.println(relleno + "\n" +
                        relleno + relleno + "\n" +
                        relleno + relleno + relleno + "\n" +
                        relleno + relleno + "\n" +
                        relleno + "\n");
                break;
            default:
                System.out.println("Introduce bien la manera de la orientación como se explica en el enunciado.");
                break;
        }
    }
}