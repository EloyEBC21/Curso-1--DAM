import java.util.*;

public class Ejercicio25 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce un texto:");
        String texto = sc.nextLine();
        System.out.println();

        System.out.println("Primera letra: " + texto.charAt(0));
        System.out.println();

        System.out.println("Ultima letra: " + texto.charAt(texto.length()-1));
        System.out.println();

        System.out.println("La palabra empieza por '" + texto.charAt(0) + "' y termina por '" + texto.charAt(texto.length()-1)+"'");

    }
}