import java.util.*;

public class Ejercicio14 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("Introduce el número de huevos que quieres cocer: ");
        int numHuevos = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduce el numero de huevos que caben en la cazuela: ");
        int capCazuela = sc.nextInt();

        System.out.println("Los " + numHuevos + " van a tardar en cocerse: " + ((numHuevos/capCazuela+Math.ceil((numHuevos%capCazuela)/10.0))*10) + " minutos en total.");

    }
}