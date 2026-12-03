import java.util.*;
import java.lang.Math;

public class RepartoPresupuesto {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("¿Cuanto presupuesto tenemos en total?:");
        double presupuesto = sc.nextDouble();
        System.out.println();

        System.out.println("¿Cuanto porcentaje es dedicado para las Actividades Deportivas?:");
        double porcentajeDep = sc.nextDouble();
        System.out.println();

        System.out.println("¿Cuanto porcentaje es dedicado para las Actividades Culturales?:");
        double porcentajeCul = sc.nextDouble();
        System.out.println();

        System.out.println("¿Cuanto porcentaje es dedicado para las Actividades Sociales?:");
        double porcentajeSoc = sc.nextDouble();
        System.out.println();

        System.out.println("============ Resultado Presupuestos ============ \n" + "\n" +
                "Actividades Deportivas:\t" + Math.round(presupuesto * (porcentajeDep / 100.0)) + "€" + "\n" +
                "Actividades Culturales:\t" + Math.round(presupuesto * (porcentajeCul / 100.0)) + "€" + "\n" +
                "Actividades Sociales:\t" + Math.round(presupuesto * (porcentajeSoc / 100.0)) + "€" + "\n");

    }
}