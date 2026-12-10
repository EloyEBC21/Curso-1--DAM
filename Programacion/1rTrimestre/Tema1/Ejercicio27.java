import java.util.*;

public class Ejercicio27 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Dame la frase:");
        String frase = sc.nextLine();
        System.out.println();

        System.out.println("Vocal de la frase:");
        String vocal = sc.next();
        System.out.println();

        String resultado = frase.replaceAll("[aeiouAEIOU]", vocal);
        System.out.println("Tu nueva frase es: " + resultado);
    }
}