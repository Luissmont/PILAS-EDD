import java.util.Deque;
import java.util.LinkedList;

public class GestorComandos {

    private final Deque<Comando> pila_atras_undo;
    private final Deque<Comando> pila_adelante_redo;

    public GestorComandos() {
        this.pila_atras_undo = new LinkedList<>();
        this.pila_adelante_redo = new LinkedList<>();
    }

    public void hacer_accion(Comando la_accion) {
        if (la_accion == null) {
            System.err.println("No puede ejecutar una accion nula.");
            return;
        }

        System.out.println(la_accion.funcion_ejecutar());

        this.pila_atras_undo.push(la_accion);

        this.pila_adelante_redo.clear();

        System.out.println("  Memoria de Rehacer borrada.");
    }

    public Comando ir_atras_undo() {
        if (pila_atras_undo.isEmpty()) {
            System.out.println(" No hay nada para volver atrás.");
            return null;
        }

        Comando la_vuelta = this.pila_atras_undo.pop();

        this.pila_adelante_redo.push(la_vuelta);

        System.out.println(la_vuelta.funcion_deshacer());
        return la_vuelta;
    }

    public Comando ir_adelante_redo() {
        if (pila_adelante_redo.isEmpty()) {
            System.out.println("No hay nada para re-hacer.");
            return null;
        }

        Comando el_redo = this.pila_adelante_redo.pop();

        this.pila_atras_undo.push(el_redo);

        System.out.println(el_redo.funcion_rehacer());
        return el_redo;
    }

    public boolean se_puede_deshacer() {
        return !pila_atras_undo.isEmpty();
    }

    public boolean se_puede_rehacer() {
        return !pila_adelante_redo.isEmpty();
    }
}