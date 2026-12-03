package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio2
 */
public class Ejercicio2 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Quieres que los numeros se introduzcan de manera ascendente o descendente?");
        String metodo = sc.nextLine();

        System.out.println("Introduce el 1r numero:");
        int numeroUno = sc.nextInt();
        System.out.println();

        System.out.println("Introduce el 2o numero:");
        int numeroDos = sc.nextInt();
        System.out.println();

        System.out.println("Introduce el 3r numero:");
        int numeroTres = sc.nextInt();
        System.out.println();

        if (metodo.equalsIgnoreCase("descendente")) {
            if (numeroUno > numeroDos && numeroDos > numeroTres) {
                System.out.println(numeroUno + " > " + numeroDos + " > " + numeroTres);
            } else if (numeroUno < numeroDos && numeroDos > numeroTres) {
                System.out.println(numeroDos + " > " + numeroUno + " > " + numeroTres);
            } else {
                System.out.println(numeroTres + " > " + numeroDos + " > " + numeroUno);
            }
        } else if (metodo.equalsIgnoreCase("ascendente")) {
            if (numeroUno < numeroDos && numeroDos < numeroTres) {
                System.out.println(numeroUno + " < " + numeroDos + " < " + numeroTres);
            } else if (numeroUno > numeroDos && numeroDos < numeroTres) {
                System.out.println(numeroDos + " < " + numeroUno + " < " + numeroTres);
            } else {
                System.out.println(numeroTres + " < " + numeroDos + " < " + numeroUno);
            }
        } else {
            System.out.println("No has introducido bien la manera de orden de números");
        }
    }
}