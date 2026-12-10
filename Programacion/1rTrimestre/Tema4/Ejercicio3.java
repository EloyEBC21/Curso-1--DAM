package Tema4;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio3 {

    public static double suma(double a, double b) {
        return a + b;
    }

    public static double resta(double a, double b) {
        return a - b;
    }

    // Estrictamente mayor/menor según especificación (igualdad devuelve false)
    public static boolean mayor(double a, double b) {
        return a > b;
    }

    public static boolean menor(double a, double b) {
        return a < b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Introduce el primer número: ");
        double primero = scanner.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double segundo = scanner.nextDouble();

        String operacion;
        Object resultado = null;
        boolean operacionValida = false;

        // Reintenta hasta recibir una operación soportada o "salir"
        do {
            System.out.print("Operación (sumar, restar, mayor, menor, salir): ");
            operacion = scanner.next().trim().toLowerCase(Locale.ROOT);

            switch (operacion) {
                case "sumar":
                    resultado = suma(primero, segundo);
                    operacionValida = true;
                    break;
                case "restar":
                    resultado = resta(primero, segundo);
                    operacionValida = true;
                    break;
                case "mayor":
                    resultado = mayor(primero, segundo);
                    operacionValida = true;
                    break;
                case "menor":
                    resultado = menor(primero, segundo);
                    operacionValida = true;
                    break;
                case "salir":
                    operacionValida = true;
                    break;
                default:
                    System.out.println("Operación no válida.");
            }
        } while (!operacionValida);

        if (!"salir".equals(operacion)) {
            System.out.println("Resultado: " + resultado);
        }

        scanner.close();
    }
}