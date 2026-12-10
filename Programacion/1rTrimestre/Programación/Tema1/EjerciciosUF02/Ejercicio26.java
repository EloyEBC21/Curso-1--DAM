import java.util.*;

public class Ejercicio26 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce un archivo: ");
        String nombreArchivo = sc.nextLine();
        System.out.println();
        
        System.out.println("¿Empieza por 'documento'?: " + nombreArchivo.startsWith("documento"));
        System.out.println();

        System.out.println("¿Es de tipo PDF? :" + nombreArchivo.endsWith(".pdf"));
        System.out.println();

        System.out.println("¿Contiene la palabra 'tema'?: " + nombreArchivo.contains("tema"));
        

    }
}