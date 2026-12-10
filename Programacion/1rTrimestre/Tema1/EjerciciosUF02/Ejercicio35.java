import java.util.Locale;
import java.util.Scanner;

public class Ejercicio35 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("== Bienvenid@ a la atracción == \n");
        System.out.println("Introduce tu edad: ");
        int edad = sc.nextInt();

        System.out.println("Introduce tu altura en cm: ");
        int alutra = sc.nextInt();

        System.out.println("¿Subes con un adulto?: ");
        boolean adulto = sc.nextBoolean();

        boolean condicion1 = (edad >= 12 && alutra >= 140);
        boolean condicion2 = (edad > 9 && adulto == true);
        
        System.out.println("\n ¿Puede subir a la atracción?:" + (condicion1 || condicion2));

    }
}