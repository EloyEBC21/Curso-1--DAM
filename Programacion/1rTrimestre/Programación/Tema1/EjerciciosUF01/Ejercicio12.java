import java.util.*;
import java.lang.Math;

public class Ejercicio12{

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        
        System.out.println("Introduce el valor a: ");
        int a = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduce el valor b: ");
        int b = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduce el valor c: ");
        int c = sc.nextInt();

        // No entiendo porque no funciona
        System.out.println("x1 = " + ((-b + (Math.sqrt(Math.pow(b, 2) - 4 * a * c)))/2*a));
        System.out.println("x2 = " + ((-b - (Math.sqrt(Math.pow(b, 2) - 4 * a * c)))/2*a));

    }
}