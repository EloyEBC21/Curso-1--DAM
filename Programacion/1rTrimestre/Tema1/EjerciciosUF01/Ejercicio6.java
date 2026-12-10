public class Ejercicio6{
    public static void main(String[] args) {
        int total = 100;
        double IVA = total%21;
        double reducido = total%10;
        double superreducido = total%4;

        System.out.println("Precio total: " + total);
        System.out.println();
        System.out.println("Precio IVA: " + IVA);
        System.out.println();
        System.out.println("Precio reducido: " + reducido);
        System.out.println();
        System.out.println("Precio superreducido: " + superreducido);
    }
}