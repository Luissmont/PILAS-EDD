public class Comando {

    private final String nombre_accion;

    public Comando(String nombre) {
        this.nombre_accion = nombre;
    }

    public String funcion_ejecutar() {
        return " Se ejecuto" + nombre_accion;
    }

    public String funcion_deshacer() {
        return " vuelta atras se deshizo " + nombre_accion;
    }

    public String funcion_rehacer() {
        return "Adelante se rehizo" + nombre_accion;
    }

    public String dame_nombre() {
        return nombre_accion;
    }
}