import java.util.*;

public class Ejercicio36 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {
        
        System.out.println("Nombre del usuario: ");
        String usuario = sc.nextLine();

        boolean boolAdmin = !usuario.substring(0,5).equals("admin");

        boolean contGuion = usuario.contains("_");
            
        boolean startGuion = !usuario.substring(usuario.length()-1,usuario.length()).equals("_");
        
        boolean lengthUsuario = usuario.length()>=6;

        System.out.println("¿Nombre valido?: " + (boolAdmin&&contGuion&&startGuion&&lengthUsuario));
    }
}