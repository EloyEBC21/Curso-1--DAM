import java.util.*;

public class Ejercicio33 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce tu frase");
        String frase = sc.nextLine();
        System.out.println();
        

        String letraMayus = frase.substring(0,1).toUpperCase();
        String nuevaFrase = frase.substring(1,frase.length());
        nuevaFrase = letraMayus+nuevaFrase;

        System.out.println("Tu frase con la primera mayúscula es: " + nuevaFrase);

    }
}