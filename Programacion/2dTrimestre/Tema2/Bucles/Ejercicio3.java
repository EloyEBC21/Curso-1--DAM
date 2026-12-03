package Tema2.Bucles;
import java.util.*;

public class Ejercicio3 {
static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {

        /* 14. Pato pato pato */

        System.out.println("Introduce un numero para saber cuantos patos hay entre estos:");
        int patos = sc.nextInt();

        for (int i = 0; i < patos; i++) {
            if (i%7==0||i%10==7) {
            System.out.println("pato");           
            } else {
                System.out.println(i);
            }
        }
    }

}