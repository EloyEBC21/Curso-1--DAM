import java.util.*;

public class Ejercicio2 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    static Random rand = new Random();

    public static void main(String[] args) {

        /* Variables que vamos a usar */
        int cont = 0;
        int precioEntr;
        double TotalEntr = 0;
        int precMax = 0;

        /* Pedimos cuantas entradas hemos vendido */
        System.out.println("Introduce el número de entradas vendidas:");
        int entrVend = sc.nextInt();

        while (cont < entrVend) {                       // -- Se que esto se puede hacer con un fori, pero he preferido hacerlo con while. 
            
            /* Hacemos un bucle para simular los precios de las ventas */
            
            precioEntr = rand.nextInt(5, 13);           // Aqui generamos las "ventas" con un random que genere desde el 5 - 12.
            
            if (precioEntr != 11) {
                
                /* Mientras que el número no sea 11, almacenaremos el resultado en TotalEntr y sumaremos +1 al contador */

                cont++;
                System.out.println("Entrada " + cont + ": " + precioEntr + "€");    // Mostraremos por pantalla el precio de la entrada vendida.
                TotalEntr = TotalEntr + precioEntr;
            }
            if (precioEntr == 12) {

                /* Caso que genere 12. Aumentaremos el precio de la variable precMax */

                precMax++;
            }
        }

        String d2decimales = String.format("%.2f", (TotalEntr / entrVend));         // Ponemos formato para que muestre los centimos

        /* Mostramos por pantalla el resultado del programa. */
        System.out.println("\n" + "-- RESUMEN DE SESIÓN -- " + "\n" +
                "Recaudación total: " + ((int) TotalEntr) + "€" + "\n" +
                "Recaudación media: " + d2decimales + "€" + "\n" +
                "Etradas a precio máximo: " + precMax);

    }

}