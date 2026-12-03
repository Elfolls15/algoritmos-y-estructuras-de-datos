public class Accion {
    public enum Tipo { COMPLETAR, ELIMINAR }

    private final Tipo tipo;
    private final Tarea tarea;

    public Accion(Tipo tipo, Tarea tarea) {
        this.tipo = tipo;
        this.tarea = tarea;
    }

    public Tipo getTipo() { return tipo; }

    public Tarea getTarea() { return tarea; }
}
