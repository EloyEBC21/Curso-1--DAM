package Tema4.metodosExternos;

import Tema4.funcionesExternas.FuncionesExternas;
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce una cadena de texto: ");
        String texto = scanner.nextLine();

        System.out.print("Introduce el carácter a buscar: ");
        String entradaChar = scanner.nextLine();

        // Toma el primer carácter introducido; evita StringIndexOutOfBoundsException si está vacío
        if (entradaChar.isEmpty()) {
            System.out.println("No se introdujo ningún carácter.");
        } else {
            char objetivo = entradaChar.charAt(0);
            int apariciones = FuncionesExternas.contarCaracter(texto, objetivo);
            System.out.println("El carácter '" + objetivo + "' aparece " + apariciones + " veces.");
        }

        scanner.close();
    }
}
