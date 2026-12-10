import java.util.*;

public class Ejercicio10{

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce la nota de tu primer exámen: ");
        double notaPrim = sc.nextDouble();
        sc.nextLine();

        System.out.println("¿Que nota quieres sacar en el trimestre? ");
        double notaEsp = sc.nextDouble();

        System.out.println("Para tener un " + notaEsp + " en el trimestre necesitas sacar un " + ((notaEsp+notaPrim)/2) + " en el segundo examen");
        
    }
}