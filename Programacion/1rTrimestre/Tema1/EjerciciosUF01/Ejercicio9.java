import java.util.*;

public class Ejercicio9 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {        

        System.out.println("Cuantas horas trabajas al dia?: ");
        double horasTrabajadas = sc.nextDouble();
        sc.nextLine();

        System.out.println("Cuanto cobras por hora trabajada?: ");
        double cobroHora = sc.nextDouble();
        sc.nextLine();

        System.out.println("Cuantos dias trabajas al mes?: ");
        int diasTrabajados = sc.nextInt();

        System.out.println("Has trabajado " + diasTrabajados + " dias cobrando " + cobroHora + "€ y trabajando " + horasTrabajadas + "h cada dia");
        System.out.println("Por lo que estas facturando: " + ((horasTrabajadas*cobroHora)*diasTrabajados) + "€ al mes");

        sc.close();

    }
}