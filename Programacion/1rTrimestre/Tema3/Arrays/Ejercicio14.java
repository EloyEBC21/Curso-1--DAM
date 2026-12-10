package Tema3.Arrays;

import java.util.*;

/**
 * Ejercicio14
 */
public class Ejercicio14 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    static Random rand = new Random();

    public static void main(String[] args) {

        boolean[] habitaciones = new boolean[20];

        for (int i = 0; i < habitaciones.length; i++) {
            boolean buleanoRand = rand.nextBoolean();
            habitaciones[i] = buleanoRand;
        }

        boolean encendido = false;

        while (!encendido) {

            System.out.println("\n" + "1) Reserva hapitación por número." + "\n" + "\n"
                    + "2) Consultar primera habitación libre." + "\n" + "\n"
                    + "3) Salir");

            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Que habitación quieres reservar?: (1-20)");
                    int numHab = sc.nextInt();
                    if (habitaciones[numHab - 1]) {
                        System.out.println("reserva correctamente");
                    } else {
                        System.out.println("habitación ya ocupada");
                    }
                    break;
                case 2:
                    int cont = 0;
                    while (habitaciones[cont] == false) {
                        cont++;
                    }
                    System.out.println("La habitación " + (cont + 1) + " está líbre");
                    break;
                case 3:
                    System.out.println("Sayonara baiby");
                    encendido = true;
                    break;
                default:
                    System.out.println("Introduce bien las opciones.");
                    break;
            }

        }

    }
}