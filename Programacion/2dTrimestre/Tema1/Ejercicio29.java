import java.util.*;

public class Ejercicio29 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce tu nombre: ");
        String nombre = sc.nextLine();
        System.out.println();

        System.out.println("Introduce tu Primer apellido: ");
        String primApellido = sc.nextLine();
        System.out.println();

        System.out.println("Introduce tu Segundo apellido: ");
        String segApellido = sc.nextLine();
        System.out.println();

        String dominio = "@iesLasenia.es";
        String correoElec = nombre.substring(0, 3) + primApellido.substring(0, 3) + segApellido.substring(0, 3) + dominio; 
        System.out.println("Tu correo es: " + correoElec);
        
    }
}