public class Ejercicio3{
    public static void main(String[] args) {
        String titulo = "Interestellar";
        String director = "Christopher Nolan";
        int anoEstreno = 2014;
        /* 
        Aqui lo podemos hacer de varias maneras:
        
        Podemos hacer que la variable sea double para que simplemente cambie la nota misma siendo:
        double nota = 8.7;

        o

        Hacerlo a la larga y hacerlo "completamente"

        String nota = 8.7/10;

        Simplemente me gusta comentar cuando hay mas de 1 forma de hacerlo
        
        */

        double nota = 8.7;
        boolean nominacion = true;

        System.out.println("===== FICHA DE LA PELÍCULA =====");
        System.out.println();
        System.out.println("Título: " + titulo);
        System.out.println();
        System.out.println("Director: " + director);
        System.out.println();
        System.out.println("Año: " + anoEstreno);
        System.out.println();
        System.out.println("Puntuación: " + nota + "/10" );
        System.out.println();
        System.out.println("Nominada al Oscar: " + nominacion);
        System.out.println();
        System.out.println("================================");
        }
}