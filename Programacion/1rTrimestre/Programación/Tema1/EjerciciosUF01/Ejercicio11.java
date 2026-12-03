import java.util.*;
import java.lang.Math;

public class Ejercicio11{

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {

        
        System.out.println("¿Cuanto pesas? (Kg)");
        double pesaje=sc.nextDouble();
        sc.nextLine();

        System.out.println("¿Cuanto mides? (M)");
        double altura=sc.nextDouble();
        
        System.out.println("Tu icm = " + pesaje + " / " + altura + " = " + (pesaje/Math.pow(altura, 2)));


    }
}