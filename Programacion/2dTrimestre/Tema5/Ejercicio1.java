package Tema5;

import java.util.*;

public class Ejercicio1 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        ArrayList<Double> aListDouble = new ArrayList<>();
        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n" + "Selecciona que quieres hacer:" + "\n" +
                    " 1. Introducir una temperatura nueva" + "\n" +
                    " 2. Mostrar todas las temperaturas registradas" + "\n" +
                    " 3. Calcular la temperatura media" + "\n" +
                    " 4. Buscar la temperatura máxmia y mínima " + "\n" +
                    " 5. Contar cuantos días se ha superado una temperatura" + "\n" +
                    " 0. Salir" + "\n");

            opcion = sc.nextInt();
            System.out.println();

            if (opcion == 0) {
                System.out.println("Hecho por Eloy Ballester Chust");
            } else if (aListDouble.isEmpty() && opcion != 1) {
                /*
                 * Comprobamos que el usuario introduce primero una temperatura para que la
                 * lista no esté vacia
                 */
                System.out.println("\n" + "Primero de todo introduce una temperatura a la lista, animal" + "\n");
            } else {

                switch (opcion) {
                    case 1:
                        System.out.println("Introduce la nueva temperatura que quieres añadir");
                        double newTem = sc.nextDouble();
                        aListDouble = addTemperatura(aListDouble, newTem);
                        break;
                    case 2:
                        mostrarTemperaturas(aListDouble);
                        break;
                    case 3:
                        mediaTemp(aListDouble);
                        break;
                    case 4:
                        tempMinMax(aListDouble);
                        break;
                    case 5:
                        System.out.println(
                                "¿Introduce una temperatura para saber cuantos dias han sobrepasado esa temperatura?");
                        Double limite = sc.nextDouble();
                        contarSuperadas(aListDouble, limite);
                        break;
                    default:
                        System.out.println("Introduce un valor valido, animal" + "\n");
                        break;
                }

            }

        }

    }

    public static ArrayList<Double> addTemperatura(ArrayList<Double> listTem, Double newTem) {
        /* Aqui implementamos la nueva temperatura a la ArrayList */

        listTem.add(newTem);
        return listTem;
    }

    public static void mostrarTemperaturas(ArrayList<Double> listTem) {
        /* Recorremos la ArrayList con un simple bucle */
        int cont = 1;

        for (Double temp : listTem) {
            /*
             * Pasamos los valores de ArrayList a un Double par poder enseñarlo por pantalla
             */
            System.out.println(cont + ". " + temp);
            cont++;
        }
    }

    public static void mediaTemp(ArrayList<Double> listTemp) {

        /*
         * Contamos la cantidad de temperaturas introducidas a la lista para poder saber
         * la media
         */
        double numMed = listTemp.size();
        double totalMed = 0;

        for (int i = 0; i < listTemp.size(); i++) {
            /*
             * Ahora sumamos todas las temperaturas en una variable para poder dividirlo con
             * la cantidad de temperaturas
             */
            totalMed += listTemp.get(i);
        }

        /* Mostramos por pantalla el resultado */
        System.out.println("La media de temperaturas es: " + (totalMed / numMed));

    }

    public static void tempMinMax(ArrayList<Double> templist) {
        /* Escojemos el primer valor de la ArrayList como referente de ambos valores */
        double tempMin = templist.get(0);
        double tempMax = templist.get(0);

        for (int i = 0; i < templist.size(); i++) {
            if (tempMin > templist.get(i)) {
                /* Si es menor que tempMin */
                tempMin = templist.get(i);
            }
            if (tempMax < templist.get(i)) {
                /* Si es mayor que tempMax */
                tempMax = templist.get(i);
            }
        }
        System.out.println("La temperatura mas alta es: " + tempMax + "\n" +
                "La temperatura mas baja es: " + tempMin + "\n");
    }

    public static void contarSuperadas(ArrayList<Double> listTemp, Double limite) {
        int contador = 0;

        /* Recorremos la ArrayList */
        for (double temp : listTemp) {
            if (temp > limite) {
                /* Si la temperatura es mayor al limite que el usuario ha introducido */
                contador++;
            }
        }
        System.out.println("Días que han superado " + limite + ": " + contador);
    }

}