import java.util.*;

public class Ejercicio19 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce el dividendo: ");
        int dividendo = sc.nextInt();
        System.out.println();

        System.out.println("Introduce el divisor: ");
        int divisor = sc.nextInt();
        System.out.println();

        System.out.println("El resultado de la división entera es: " + (dividendo / divisor) + " y el resto es: "
                + (dividendo % divisor));
        System.out.println("El resultado de la división decimál es: " + ((double) (dividendo / divisor)));
    }
}