import java.util.Locale;
import java.util.Scanner;

public class Ejercicio8{

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {
        
        System.out.println("Introduce un nuúmero que desées: ");
        double numDeseado = sc.nextDouble();
        sc.nextLine();

        System.out.println("Introduce otro número para poder operar con el número previo: ");
        double numSecDeseado = sc.nextDouble();

        System.out.println(numDeseado + " + " + numSecDeseado + " = " + (numDeseado+numSecDeseado));
        System.out.println(numDeseado + " - " + numSecDeseado + " = " + (numDeseado-numSecDeseado));
        System.out.println(numDeseado + " * " + numSecDeseado + " = " + (numDeseado*numSecDeseado));
        System.out.println(numDeseado + " / " + numSecDeseado + " = " + (numDeseado/numSecDeseado));

    }
}