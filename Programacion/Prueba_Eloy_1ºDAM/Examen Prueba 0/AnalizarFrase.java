import java.util.*;
public class AnalizarFrase {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {
        
        System.out.print("Introduce tu frase:");
        String frase = sc.nextLine().toLowerCase();
        System.out.print("Introduce la palabra a buscar:");
        String palabraBuscar = sc.nextLine().toLowerCase();
        System.out.println();

        boolean comprobanteUno = frase.contains(palabraBuscar);
        frase = frase.substring(frase.indexOf(palabraBuscar) +1);
        boolean comprobanteDos = frase.contains(palabraBuscar);

        System.out.println("ANALISIS COMPLETADO:");
        System.out.println("¿Aparece la palabra '" + palabraBuscar + "' 2 o mas veces?: " + (comprobanteUno&&comprobanteDos));

    }
    
}