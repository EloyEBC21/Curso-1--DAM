import java.util.*;

public class GeneradorRand {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    static Random rand = new Random();

    public static void main(String[] args) {

        int num1 = rand.nextInt(0,10);
        int num2 = rand.nextInt(0,10);
        int num3 = rand.nextInt(0,10);

        boolean verificar = num1==num2 || num2==num3 || num1==num3;

        System.out.println("Números generados: " + num1 + ", " + num2 + ", " + num3 + "\n"+
                           "¿Número repetido? " + (verificar)
        );

    }

}
