import java.util.*;

public class Ejercicio18 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String arg[]) {

        System.out.println("Introduce tu peso:");
        double pesaje = sc.nextDouble();

        System.out.println("El peso que has introducido es: " + pesaje + ", pero para mí pesas: " + ((int) pesaje));

    }
}