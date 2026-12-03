import java.util.*;

public class Ejercicio32 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce el numero de tél.: ");
        String numTel = sc.nextLine();
        System.out.println();

        String prefijo = numTel.substring(0,numTel.indexOf("-"));
        System.out.println("Prefijo: " + prefijo);
        System.out.println();

        numTel = numTel.substring(numTel.indexOf("-")+1);
        System.out.println("Teléfono: " + numTel);
        System.out.println();

        boolean validacion = numTel.length()==9;
        System.out.println("¿Número válido?: " + validacion);
    }
}