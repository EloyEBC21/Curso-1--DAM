package Tema4;
import java.util.Scanner;

public class Ejercicio1 {

    public static boolean esCapicúa(int numero) {
        if (numero < 0) {
            return false;
        }

        int original = numero; // Guardamos el valor original para comparar al final
        int invertido = 0;

        // Construimos el número invertido extrayendo el último dígito en cada vuelta
        while (numero > 0) {
            int digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero /= 10;
        }

        return original == invertido;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int valorNumero;

        // Pedimos un número entero positivo válido
        do {
            System.out.print("Introduce un número entero positivo: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Entrada no válida. Introduce un número entero positivo: ");
                scanner.next();
            }
            valorNumero = scanner.nextInt();

            if (valorNumero < 0) {
                System.out.println("El número debe ser positivo.");
            }
        } while (valorNumero < 0);

        // Pasamos el número como argumento y procesamos el resultado
        if (esCapicúa(valorNumero)) {
            System.out.println("El número " + valorNumero + " es capicúa");
        } else {
            System.out.println("El número " + valorNumero + " NO es capicúa");
        }

        scanner.close();
    }
}