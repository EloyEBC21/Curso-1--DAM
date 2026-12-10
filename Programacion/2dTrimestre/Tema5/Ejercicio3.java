package Tema5;

import java.util.*;

public class Ejercicio3 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        ArrayList<String> aListProductos = new ArrayList<>();
        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\nSelecciona que quieres hacer:\n" +
                    " 1. Registrar las puntuaciones de los participantes\n" +
                    " 2. Mostrar las puntuaciones ordenadas de mayor a menor\n" +
                    " 3. Calcular la puntuación media del campeonato\n" +
                    " 4. Obtener la puntuación mas alta\n" +
                    " 5. Eliminar las puntuaciones por debajo de la media\n" +
                    " 0. Salir\n");

            if (!sc.hasNextInt()) {
                System.out.println("\nIntroduce un valor valido, animal\n");
                sc.nextLine();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el '\n' residual
            System.out.println();

            if (opcion == 0) {
                System.out.println("Hecho por Eloy Ballester Chust");
            } else if (aListProductos.isEmpty() && opcion != 1) {
                System.out.println("\nPrimero de todo introduce un producto a la lista, animal\n");
            } else {

                switch (opcion) {
                    case 1:
                        System.out.println("Introduce el numero de participantes que quieres añadir:");
                        int numPart = sc.nextInt();

                        
                        break;
                    case 2:
                        
                        break;
                    case 3:
                        
                        break;
                    case 4:
                        
                        break;
                    case 5:
                        
                        break;
                    default:
                        System.out.println("Introduce un valor valido, animal\n");
                        break;
                }

            }

        }

    }

}