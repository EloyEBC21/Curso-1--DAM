package Tema8.Ejercicio4;

/* Constructor Principal*/
abstract class Unidad {

    static int Id;  //Tiene que tener una Id que no repita.
    static String Nombre;   // Su propio nombre.
    static int anyo;    // El año que se creo en formato año (aaaa).
    static boolean estado;  // Estado de esta unidad. "activo o inactivo"

    /* Getters y Setters */
    public static int getId() {
        return Id;
    }

    public static void setId(int id) {
        Id = id;
    }

    public static String getNombre() {
        return Nombre;
    }

    public static void setNombre(String nombre) {
        Nombre = nombre;
    }

    public static int getAnyo() {
        return anyo;
    }

    public static void setAnyo(int anyo) {
        Unidad.anyo = anyo;
    }

    public static boolean isEstado() {
        return estado;
    }

    public static void setEstado(boolean estado) {
        Unidad.estado = estado;
    }

}