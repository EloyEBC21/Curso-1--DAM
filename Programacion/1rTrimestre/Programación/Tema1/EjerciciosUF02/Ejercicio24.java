import java.util.*;

public class Ejercicio24{
    public static void main(String[] args) {
        Random rand = new Random();
        double distancia = rand.nextDouble(70, 95);
        double angulo = rand.nextDouble(45,80);
        boolean nulo = rand.nextBoolean();

        System.out.println("--------------- Resultados ---------------");
        System.out.println();
        System.out.println("1r Participante");
        String d2decimales = String.format("%.4f", (distancia));
        System.out.println("Distancia del lanzamiento: " + d2decimales);
        System.out.println();

        angulo = rand.nextDouble(45,80);
        d2decimales = String.format("%.3f", angulo);
        System.out.println("Ángulo del lanzamiento: " + d2decimales);
        System.out.println();

        nulo = rand.nextBoolean();
        System.out.println("¿Nulo?: " + nulo);
        System.out.println();

        System.out.println("-----------------------------------------");
        System.out.println();

        System.out.println("2do Participante");
        distancia = rand.nextDouble(70, 95);
        d2decimales = String.format("%.4f", (distancia));
        System.out.println("Distancia del lanzamiento: " + d2decimales);
        System.out.println();

        angulo = rand.nextDouble(45,80);
        d2decimales = String.format("%.3f", angulo);
        System.out.println("Ángulo del lanzamiento: " + d2decimales);
        System.out.println();

        nulo = rand.nextBoolean();
        System.out.println("¿Nulo?: " + nulo);
        System.out.println();

        System.out.println("-----------------------------------------");
        System.out.println();

        System.out.println("3r Participante");
        distancia = rand.nextDouble(70, 95);
        d2decimales = String.format("%.4f", (distancia));
        System.out.println("Distancia del lanzamiento: " + d2decimales);
        System.out.println();

        angulo = rand.nextDouble(45,80);
        d2decimales = String.format("%.3f", angulo);
        System.out.println("Ángulo del lanzamiento: " + d2decimales);
        System.out.println();

        nulo = rand.nextBoolean();
        System.out.println("¿Nulo?: " + nulo);
        System.out.println();

        System.out.println("-----------------------------------------");
    }
}