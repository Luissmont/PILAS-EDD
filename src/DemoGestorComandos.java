public class DemoGestorComandos {

    public static void main(String[] args) {

        System.out.println("Gestor de comandos");
        GestorComandos gestor = new GestorComandos();

        System.out.println("\n Hacer cosas");
        gestor.hacer_accion(new Comando("Pintar de rojo"));
        gestor.hacer_accion(new Comando("Borrar icono"));
        gestor.hacer_accion(new Comando("Guardar archivo"));

        System.out.println("\n¿Deshacer es posible? " + gestor.se_puede_deshacer());
        System.out.println("¿Rehacer es posible? " + gestor.se_puede_rehacer());

        System.out.println("\n Ir atras (undo)");
        gestor.ir_atras_undo();
        gestor.ir_atras_undo();

        System.out.println("\n¿Rehacer es posible ahora? " + gestor.se_puede_rehacer());

        System.out.println("\n Ir adelante (redo)");
        gestor.ir_adelante_redo();

        System.out.println("\n Hacer algo nuevo (esto borra el redo)");
        gestor.hacer_accion(new Comando("Escribir nota"));

        System.out.println("\n Comprobar estados de deshacer/rehacer");
        System.out.println("Rehacer es posible an? " + gestor.se_puede_rehacer());
        gestor.ir_adelante_redo();

        System.out.println("\n Manejo de borde (deshacer todo)");
        gestor.ir_atras_undo();
        gestor.ir_atras_undo();
        gestor.ir_atras_undo();

        System.out.println("\n fin");
    }
}