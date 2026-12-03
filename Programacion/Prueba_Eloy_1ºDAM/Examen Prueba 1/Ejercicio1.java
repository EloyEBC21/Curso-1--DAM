import java.util.*;

public class Ejercicio1 {

    /* Ejercicio 1. Venta de entradas */

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        
        boolean compEdad = true; // Variable que usaremos como comprobante
        int edad;                // (0.0)

        /*
         * Precios entradas, los pongo como variables por si "un futuro" el cine
         * quisiera cambiar los precios.
         */
        double precEntr = 10;
        double precEntrEdad = 9;
        double precEntrDiaEsp = 5;

        do {

            /* Comprobante para saber si el usuario ha puesto un núm válido. */

            System.out.print("Edad: ");
            edad = sc.nextInt();

            if (edad > 0) {
                compEdad = false;
            }

        } while (compEdad);

        /* Solicitamos al cliente que desea */

        System.out.println("¿Qué día es la sesión? (1-7):");
        int diaPeli = sc.nextInt();
        sc.nextLine();

        System.out.print("¿Tienes carnet de estudiante? (S | N):");
        String carEstudiante = sc.nextLine();
        double descEstudiante = 0.70;                                       //Añadimos en una variable el descuento por si se quisiera cambiar

        System.out.print("¿La sesión en 3D? (S | N):");
        String ses3D = sc.nextLine();
        double pago3d = 2;                                                  //Añadimos es una variable el pago a una sesión 3d

        /* Como se llama varias vezes lo he puesto en una variable. */
        boolean verfEdad = edad <= 12 || edad > 65;

        if (diaPeli == 3) {

            /* Caso que sea el dia de la peli */

            if (ses3D.equalsIgnoreCase("s")) {

                /* Caso que si quira una sesión 3D */

                System.out.println("El precio de tu entrada es " + (precEntrDiaEsp + pago3d) + "€");

            } else {

                System.out.println("El precio de tu entrada es " + (precEntrDiaEsp) + "€");

            }

        } else if (verfEdad) {

            /* Caso que sean -12 años o +65 años */

            if (ses3D.equalsIgnoreCase("s")) {

                /* Caso que si quira una sesión 3D */

                System.out.println("El precio de tu entrada es " + (precEntrEdad + pago3d) + "€");

            } else {

                System.out.println("El precio de tu entrada es " + (precEntrEdad) + "€");

            }
        } else if (carEstudiante.equalsIgnoreCase("s")) {

            /* Caso si tiene carnet estudiante */

            if (ses3D.equalsIgnoreCase("s")) {

                /* Caso que si quira una sesión 3D */

                System.out.println("El precio de tu entrada es " + (precEntr = (precEntr * descEstudiante) + pago3d) + "€");

            } else {

                System.out.println("El precio de tu entrada es " + (precEntr = (precEntr * descEstudiante)) + "€");

            }
        } else {

            /* Caso que sea +13 o -64 años y no tenga carnet estudiante */

            if (ses3D.equalsIgnoreCase("S")) {

                /* Caso que si quira una sesión 3D */

                System.out.println("El precio de tu entrada es " + (precEntr + pago3d)+ "€");

            } else {

                System.out.println("El precio de tu entrada es " + precEntr + "€");
            
            }

        }
    }
}