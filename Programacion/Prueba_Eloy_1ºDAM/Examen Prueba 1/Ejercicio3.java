import java.util.*;

public class Ejercicio3 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    // La película es buena. Los efectos especiales son buenos, aunque algunas escenas resultan ABURRIDAS. La historia es bastante buena, pero el ritmo es algo lento

    public static void main(String[] args) {

        System.out.println("Introduce tu reseña:");
        String anaResPrin = sc.nextLine().toLowerCase();

        String anaRes = anaResPrin;
        String palabraBueno = "buena";
        String palabraAburrida = "aburrida";
        boolean comprobanteUno = true;
        boolean comprobanteDos = true;
        int contBueno = 0;
        int contAburrida = 0;

        while (comprobanteUno) {

            if (anaRes.contains(palabraBueno)) {
                contBueno++;
                anaRes = anaRes.substring(anaRes.indexOf(palabraBueno) + palabraBueno.length());
            }
            if (!anaRes.contains(palabraBueno)) {
                comprobanteUno = false;
            }
        }

        anaRes = anaResPrin;

        while (comprobanteDos) {

            if (anaRes.contains(palabraAburrida)) {
                contAburrida++;
                anaRes = anaRes.substring(anaRes.indexOf(palabraAburrida) + palabraAburrida.length());
            }
            if (!anaRes.contains(palabraAburrida)) {
                comprobanteDos = false;
            }

        }
        System.out.println("\n" + " ANÁLISIS DE LA RESEÑA -- " + "\n" +
                "Apariciones de 'buena': " + contBueno + "\n" +
                "Apariciones de 'aburrida':" + contAburrida);
    }
}