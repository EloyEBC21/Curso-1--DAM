package Tema2.Condicionales;

import java.util.*;

public class Ejercicio9a {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        // Declaramos Cables
        String c1;
        String c2;
        String c3;

        // Cable 1:
        System.out.println("\n" + "Los colores de los cables SOLO pueden ser: Rojo, Azul o Blanco.");
        System.out.print("Introduce el color del 1r cable: ");
        c1 = sc.nextLine();
        System.out.println();

        if (!c1.equalsIgnoreCase("Rojo") && !c1.equalsIgnoreCase("Azul") && !c1.equalsIgnoreCase("Blanco")) {
            // Caso que el usuario introduzca mal los colores necesarios para el ejercicio.
            System.out.println("Introduce bien el color del cable como en el enunciado");
        } else {

            // Cable 2:
            System.out.print("Introduce el color del 2o cable: ");
            c2 = sc.nextLine();
            System.out.println();

            if (!c2.equalsIgnoreCase("Rojo") && !c2.equalsIgnoreCase("Azul") && !c2.equalsIgnoreCase("Blanco")) {

                System.out.println("Introduce bien el color del cable como en el enunciado");

            } else {

                // Cable 3:
                System.out.print("Introduce el color del 2o cable: ");
                c3 = sc.nextLine();
                System.out.println();

                if (!c3.equalsIgnoreCase("Rojo") && !c3.equalsIgnoreCase("Azul") && !c3.equalsIgnoreCase("Blanco")) {

                    System.out.println("Introduce bien el color del cable como en el enunciado");

                } else {

                    // Caso solución:
                    System.out.println("El anti-bombas esta pensando...");

                    int conteoAzul = 0;
                    // Comprobante de que hay +1 azul
                    if (c1.equalsIgnoreCase("Azul") == c2.equalsIgnoreCase("Azul")) {
                        conteoAzul += 1;
                    } else if (c2.equalsIgnoreCase("Azul") == c3.equalsIgnoreCase("Azul")) {
                        conteoAzul = +1;
                    } else if (c1.equalsIgnoreCase("Azul") == c3.equalsIgnoreCase("Azul")) {
                        conteoAzul = +1;
                    }

                    if (!c1.equalsIgnoreCase("Rojo") && !c2.equalsIgnoreCase("Rojo") && !c3.equalsIgnoreCase("Rojo")) {

                        // Caso de que no haya rojo en el tablero:
                        System.out.println("El anti-bombas ha cortado el 2do cable.");
                        System.out.println("Bomba neutralizada...");

                    } else if (c3.equalsIgnoreCase("Blanco")) {

                        // Caso de que el último cable sea color blanco en el tablero:
                        System.out.println("El anti-bombas ha cortado el 3er cable.");
                        System.out.println("Bomba neutralizada...");

                    } else if (conteoAzul > 1) {

                        // Caso de que haya +1 cable Azul
                        if (c1.equalsIgnoreCase("Azul") == c2.equalsIgnoreCase("Azul")) {
                            // Caso de que los Azules sean c1 y c2
                            System.out.println("El anti-bombas ha cortado el 2do cable.");
                            System.out.println("Bomba neutralizada...");
                        } else if (c2.equalsIgnoreCase("Azul") == c3.equalsIgnoreCase("Azul")) {
                            // Caso de que los Azules sean c2 y c3
                            System.out.println("El anti-bombas ha cortado el 3er cable.");
                            System.out.println("Bomba neutralizada...");
                        } else if (c1.equalsIgnoreCase("Azul") == c3.equalsIgnoreCase("Azul")) {
                            // Caso de que los Azules sean c1 y c3
                            System.out.println("El anti-bombas ha cortado el 3er cable.");
                            System.out.println("Bomba neutralizada...");
                        }

                    } else {

                        // Caso de que no es ningúno de los anteriores:
                        System.out.println("El anti-bombas ha cortado el 3er cable.");
                        System.out.println("Bomba neutralizada...");
                        
                    }
                }
            }
        }
    }
}