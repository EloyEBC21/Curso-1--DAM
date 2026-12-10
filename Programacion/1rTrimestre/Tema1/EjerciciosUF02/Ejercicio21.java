import java.util.*;

public class Ejercicio21 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Dame tu primera nota:");
        double nota = sc.nextDouble();
        double nota2 = sc.nextDouble();

        double notaReal = (nota / nota2);
        System.out.println("Nota real: " + notaReal);
        System.out.println();

        double notaProfeC = Math.floor(notaReal);
        System.out.println("Nota profesor c****n: " + notaProfeC);
        System.out.println();

        double notaProfesorJusto = Math.round(notaReal);
        System.out.println("Nota profesor justo: " + notaProfesorJusto);
        System.out.println();

        double notaProfesorBondadoso = Math.ceil(notaReal);
        System.out.println("Nota profesor bondadoso: " + notaProfesorBondadoso);

    }
}