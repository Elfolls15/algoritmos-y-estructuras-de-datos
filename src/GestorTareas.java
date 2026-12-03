import java.time.LocalDate;
import java.util.Comparator;

public class GestorTareas {
    private final ListaEnlazada<Tarea> pendientes = new ListaEnlazada<>();
    private final ListaEnlazada<Tarea> completadas = new ListaEnlazada<>();
    private final Pila<Accion> historial = new Pila<>();

    public Tarea registrar(String titulo, Prioridad prioridad, LocalDate fechaLimite) {
        Tarea tarea = new Tarea(titulo, prioridad, fechaLimite);
        pendientes.agregarAlFinal(tarea);
        return tarea;
    }

    public Tarea completar(int id) {
        Tarea tarea = pendientes.eliminar(t -> t.getId() == id);
        if (tarea == null) return null;
        tarea.marcarCompletada();
        completadas.agregarAlFinal(tarea);
        historial.apilar(new Accion(Accion.Tipo.COMPLETAR, tarea));
        return tarea;
    }

    public Tarea eliminar(int id) {
        Tarea tarea = pendientes.eliminar(t -> t.getId() == id);
        if (tarea == null) {
            tarea = completadas.eliminar(t -> t.getId() == id);
        }
        if (tarea == null) return null;
        historial.apilar(new Accion(Accion.Tipo.ELIMINAR, tarea));
        return tarea;
    }

    public Tarea editar(int id, String titulo, Prioridad prioridad, LocalDate fechaLimite) {
        Tarea tarea = buscar(id);
        if (tarea == null) return null;
        if (titulo != null) tarea.setTitulo(titulo);
        if (prioridad != null) tarea.setPrioridad(prioridad);
        if (fechaLimite != null) tarea.setFechaLimite(fechaLimite);
        return tarea;
    }

    public Tarea buscar(int id) {
        Tarea tarea = pendientes.buscar(t -> t.getId() == id);
        if (tarea != null) return tarea;
        return completadas.buscar(t -> t.getId() == id);
    }

    public String deshacer() {
        if (historial.estaVacia()) return null;

        Accion accion = historial.desapilar();
        Tarea tarea = accion.getTarea();

        if (accion.getTipo() == Accion.Tipo.COMPLETAR) {
            completadas.eliminar(t -> t.getId() == tarea.getId());
            tarea.marcarPendiente();
            pendientes.agregarAlFinal(tarea);
            return "La tarea #" + tarea.getId() + " volvio a pendientes.";
        }

        if (tarea.isCompletada()) {
            completadas.agregarAlFinal(tarea);
        } else {
            pendientes.agregarAlFinal(tarea);
        }
        return "La tarea #" + tarea.getId() + " fue restaurada.";
    }

    public Tarea siguienteTarea() {
        if (pendientes.estaVacia()) return null;
        ColaPrioridad cola = new ColaPrioridad();
        for (Tarea t : pendientes) {
            cola.insertar(t);
        }
        return cola.verSiguiente();
    }

    public ListaEnlazada<Tarea> pendientesOrdenadas(Comparator<Tarea> criterio) {
        return Ordenador.ordenar(pendientes, criterio);
    }

    public String reporte() {
        int total = pendientes.tamanio() + completadas.tamanio();
        int altas = 0;
        int medias = 0;
        int bajas = 0;
        int vencidas = 0;
        LocalDate hoy = LocalDate.now();

        for (Tarea t : pendientes) {
            switch (t.getPrioridad()) {
                case ALTA: altas++; break;
                case MEDIA: medias++; break;
                default: bajas++;
            }
            if (t.getFechaLimite().isBefore(hoy)) vencidas++;
        }

        double avance = total == 0 ? 0 : completadas.tamanio() * 100.0 / total;

        return String.format(
                "Total de tareas: %d%n"
                + "Pendientes: %d (ALTA: %d, MEDIA: %d, BAJA: %d)%n"
                + "Pendientes vencidas: %d%n"
                + "Completadas: %d%n"
                + "Avance: %.1f%%",
                total, pendientes.tamanio(), altas, medias, bajas,
                vencidas, completadas.tamanio(), avance);
    }

    public ListaEnlazada<Tarea> getPendientes() { return pendientes; }

    public ListaEnlazada<Tarea> getCompletadas() { return completadas; }
}
