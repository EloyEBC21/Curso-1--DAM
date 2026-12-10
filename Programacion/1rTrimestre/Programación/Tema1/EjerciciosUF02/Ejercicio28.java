import java.util.*;

public class Ejercicio28 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce tu correo electronico: ");
        String correoElec = sc.nextLine();
        System.out.println();

        String dominio = correoElec.substring(correoElec.indexOf("@")+1, correoElec.length());
        System.out.println("Tu dominio de correo es: " + dominio);
        
    }
}