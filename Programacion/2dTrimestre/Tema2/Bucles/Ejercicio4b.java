package Tema2.Bucles;
import java.util.Scanner;

public class Ejercicio4b {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        /* 17. ¿Número primo? */

        System.out.print("Introduce un número entero: ");
        int numero = sc.nextInt();
        boolean esPrimo = true;

        if (numero <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo) {
            System.out.println("El número " + numero + " ES primo.");
        } else {
            System.out.println("El número " + numero + " NO es primo.");
        }
        
        sc.close();
    }
}