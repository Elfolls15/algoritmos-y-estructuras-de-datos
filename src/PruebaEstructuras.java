import java.time.LocalDate;

public class PruebaEstructuras {
    public static void main(String[] args) {
        ListaEnlazada<Tarea> pendientes = new ListaEnlazada<>();
        ListaEnlazada<Tarea> completadas = new ListaEnlazada<>();
        Pila<Tarea> historial = new Pila<>();
        Cola<Tarea> colaAlta = new Cola<>();

        pendientes.agregarAlFinal(new Tarea("Estudiar para la PC", Prioridad.ALTA, LocalDate.of(2026, 12, 10)));
        pendientes.agregarAlFinal(new Tarea("Comprar utiles", Prioridad.BAJA, LocalDate.of(2026, 12, 20)));
        pendientes.agregarAlFinal(new Tarea("Subir proyecto a GitHub", Prioridad.ALTA, LocalDate.of(2026, 12, 8)));
        pendientes.agregarAlFinal(new Tarea("Preparar PPT", Prioridad.MEDIA, LocalDate.of(2026, 12, 5)));

        System.out.println("=== PENDIENTES (" + pendientes.tamanio() + ") ===");
        for (Tarea t : pendientes) System.out.println(t);

        for (Tarea t : pendientes) {
            if (t.getPrioridad() == Prioridad.ALTA) colaAlta.encolar(t);
        }
        System.out.println("\nFrente de la cola ALTA: " + colaAlta.verFrente());

        Tarea hecha = pendientes.eliminar(t -> t.getId() == 1);
        hecha.marcarCompletada();
        completadas.agregarAlFinal(hecha);
        historial.apilar(hecha);

        Tarea borrada = pendientes.eliminar(t -> t.getId() == 2);
        System.out.println("\nEliminada: " + borrada);

        System.out.println("\n=== PENDIENTES (" + pendientes.tamanio() + ") ===");
        for (Tarea t : pendientes) System.out.println(t);
        System.out.println("\n=== COMPLETADAS (" + completadas.tamanio() + ") ===");
        for (Tarea t : completadas) System.out.println(t);

        Tarea deshecha = historial.desapilar();
        completadas.eliminar(t -> t.getId() == deshecha.getId());
        deshecha.marcarPendiente();
        pendientes.agregarAlFinal(deshecha);
        System.out.println("\nTras deshacer -> pendientes: " + pendientes.tamanio()
                + ", completadas: " + completadas.tamanio());

        System.out.println("\n=== ORDENADAS POR FECHA ===");
        for (Tarea t : Ordenador.ordenar(pendientes, Ordenador.POR_FECHA)) System.out.println(t);

        System.out.println("\n=== ORDENADAS POR PRIORIDAD ===");
        for (Tarea t : Ordenador.ordenar(pendientes, Ordenador.POR_PRIORIDAD)) System.out.println(t);

        ColaPrioridad cp = new ColaPrioridad();
        for (Tarea t : pendientes) cp.insertar(t);
        System.out.println("\nSiguiente tarea a realizar: " + cp.verSiguiente());

        System.out.println("\n=== ORDEN DE ATENCION (cola de prioridad) ===");
        while (!cp.estaVacia()) System.out.println(cp.extraer());
    }
}
