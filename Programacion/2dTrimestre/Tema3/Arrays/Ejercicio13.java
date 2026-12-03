package Tema3.Arrays;
import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] caracteres = new char[20];
        int mayusculas = 0;
        int minusculas = 0;
        int digitos = 0;

        System.out.println("Por favor, introduce 20 caracteres (uno a uno):");

        for (int i = 0; i < 20; i++) {
            System.out.print("Carácter " + (i + 1) + ": ");
            String entrada = sc.next();
            caracteres[i] = entrada.charAt(0);
        }

        for (int i = 0; i < caracteres.length; i++) {
            char c = caracteres[i];
            
            if (Character.isUpperCase(c)) {
                mayusculas++;
            } else if (Character.isLowerCase(c)) {
                minusculas++;
            } else if (Character.isDigit(c)) {
                digitos++;
            }
        }

        System.out.println("\n--- Resultados del análisis ---");
        System.out.println("Letras mayúsculas: " + mayusculas);
        System.out.println("Letras minúsculas: " + minusculas);
        System.out.println("Dígitos numéricos: " + digitos);
        
        sc.close();
    }
}