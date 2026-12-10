import java.util.*;

public class Ejercicio31 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce la URL:");
        String url = sc.nextLine();
        String seguridad = url.substring(0,5);
        String comprobante = "https";
        boolean respuesta = seguridad.contains(comprobante);

        System.out.println("¿Es una conexión segura (HTTPS)? " + respuesta);

    }
}