import java.util.*;

public class Ejercicio13 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce el numero de insectos que ha traido la profesora: ");
        int insectosPatas = sc.nextInt() * 6;
        sc.nextLine();

        System.out.println("Y de arácnidos?");
        int aracnidosPatas = sc.nextInt() * 8;
        sc.nextLine();

        System.out.println("Y de crustáceos?");
        int crustaceosPatas = sc.nextInt() * 10;
        sc.nextLine();

        System.out.println("------------------------");

        System.out.println("Cuantos ciempies ha traido la profesora?");
        int numCiempies = sc.nextInt();
        sc.nextLine();
        System.out.println("Cuantos segmentos tienen estos?");
        int segCiempies = sc.nextInt() * 2;
        sc.nextLine();

        System.out.println();

        System.out.println("Y cuantos milpies ha traido?");
        int numMilpies = sc.nextInt();
        System.out.println("Cuantos segmentos tienen estos?");
        int segMilpies = sc.nextInt()*4;

        System.out.println("------------------------");

        System.out.println("En total, todos los antrópodos suman la cantidad de: " + (insectosPatas+aracnidosPatas+crustaceosPatas+(numCiempies*segCiempies)+(numMilpies*segMilpies) + " patas en total"));

    }
}