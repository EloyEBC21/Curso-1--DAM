package Tema4;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio2 {

    // Literales double (5.0 / 9.0) para forzar aritmética en punto flotante y evitar truncamiento entero
    public static double Far2Cel(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public static void main(String[] args) {
        // Locale.US fuerza el punto como separador decimal independientemente del locale del sistema
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Dime la temperatura en Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();

        // Pasa fahrenheit por valor y muestra el double sin formatear para preservar la precisión completa
        double celsius = Far2Cel(fahrenheit);
        System.out.println(fahrenheit + " grados Fahrenheit son " + celsius + " grados Celsius");

        scanner.close();
    }
}