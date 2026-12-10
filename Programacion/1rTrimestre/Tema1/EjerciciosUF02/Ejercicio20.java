import java.util.*;

public class Ejercicio20 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Kilometros recorridos:");
        double kilometros = sc.nextDouble();
        System.out.println("Horas empleadas:");
        double horas = sc.nextDouble();
        String d2decimales = String.format("%.2f", (kilometros / horas));

        System.out.println("Velocidad media: " + d2decimales + "Km/h");

    }

}