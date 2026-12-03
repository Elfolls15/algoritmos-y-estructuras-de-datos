import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final GestorTareas gestor = new GestorTareas();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");
            System.out.println();
            ejecutar(opcion);
        } while (opcion != 0);
        System.out.println("Hasta luego.");
    }

    private static void mostrarMenu() {
        System.out.println("\n===== GESTOR DE TAREAS =====");
        System.out.println(" 1. Registrar tarea");
        System.out.println(" 2. Marcar tarea como completada");
        System.out.println(" 3. Eliminar tarea");
        System.out.println(" 4. Editar tarea");
        System.out.println(" 5. Mostrar pendientes");
        System.out.println(" 6. Mostrar completadas");
        System.out.println(" 7. Ordenar pendientes (por prioridad o fecha)");
        System.out.println(" 8. Que tarea hago ahora?");
        System.out.println(" 9. Deshacer ultima accion");
        System.out.println("10. Reporte");
        System.out.println("11. Cargar tareas de ejemplo");
        System.out.println(" 0. Salir");
    }

    private static void ejecutar(int opcion) {
        switch (opcion) {
            case 1: registrarTarea(); break;
            case 2: completarTarea(); break;
            case 3: eliminarTarea(); break;
            case 4: editarTarea(); break;
            case 5: mostrarLista("TAREAS PENDIENTES", gestor.getPendientes()); break;
            case 6: mostrarLista("TAREAS COMPLETADAS", gestor.getCompletadas()); break;
            case 7: ordenarPendientes(); break;
            case 8: mostrarSiguiente(); break;
            case 9: deshacer(); break;
            case 10: System.out.println("--- REPORTE ---\n" + gestor.reporte()); break;
            case 11: cargarEjemplos(); break;
            case 0: break;
            default: System.out.println("Opcion no valida.");
        }
    }

    private static void registrarTarea() {
        String titulo = leerTexto("Titulo: ");
        Prioridad prioridad = leerPrioridad();
        LocalDate fecha = leerFecha("Fecha limite (dd/mm/aaaa): ");
        Tarea tarea = gestor.registrar(titulo, prioridad, fecha);
        System.out.println("Tarea registrada: " + tarea);
    }

    private static void completarTarea() {
        if (gestor.getPendientes().estaVacia()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        mostrarLista("TAREAS PENDIENTES", gestor.getPendientes());
        int id = leerEntero("ID de la tarea a completar: ");
        Tarea tarea = gestor.completar(id);
        if (tarea == null) {
            System.out.println("No existe una tarea pendiente con ID " + id + ".");
        } else {
            System.out.println("Completada: " + tarea);
        }
    }

    private static void eliminarTarea() {
        mostrarLista("TAREAS PENDIENTES", gestor.getPendientes());
        mostrarLista("TAREAS COMPLETADAS", gestor.getCompletadas());
        int id = leerEntero("ID de la tarea a eliminar: ");
        Tarea tarea = gestor.eliminar(id);
        if (tarea == null) {
            System.out.println("No existe una tarea con ID " + id + ".");
        } else {
            System.out.println("Eliminada: " + tarea);
        }
    }

    private static void editarTarea() {
        int id = leerEntero("ID de la tarea a editar: ");
        Tarea actual = gestor.buscar(id);
        if (actual == null) {
            System.out.println("No existe una tarea con ID " + id + ".");
            return;
        }
        System.out.println("Actual: " + actual);
        System.out.println("(Presiona Enter para dejar un dato igual)");

        System.out.print("Nuevo titulo: ");
        String titulo = entrada.nextLine().trim();

        System.out.print("Nueva prioridad (1=ALTA, 2=MEDIA, 3=BAJA): ");
        Prioridad prioridad = convertirPrioridad(entrada.nextLine().trim());

        System.out.print("Nueva fecha limite (dd/mm/aaaa): ");
        LocalDate fecha = convertirFecha(entrada.nextLine().trim());

        Tarea editada = gestor.editar(id, titulo.isEmpty() ? null : titulo, prioridad, fecha);
        System.out.println("Resultado: " + editada);
    }

    private static void ordenarPendientes() {
        System.out.println("Ordenar por: 1=Prioridad, 2=Fecha");
        int opcion = leerEntero("Elige: ");
        if (opcion == 1) {
            mostrarLista("PENDIENTES POR PRIORIDAD", gestor.pendientesOrdenadas(Ordenador.POR_PRIORIDAD));
        } else if (opcion == 2) {
            mostrarLista("PENDIENTES POR FECHA", gestor.pendientesOrdenadas(Ordenador.POR_FECHA));
        } else {
            System.out.println("Opcion no valida.");
        }
    }

    private static void mostrarSiguiente() {
        Tarea siguiente = gestor.siguienteTarea();
        if (siguiente == null) {
            System.out.println("No hay tareas pendientes. Buen trabajo!");
        } else {
            System.out.println("Tu siguiente tarea es:\n" + siguiente);
        }
    }

    private static void deshacer() {
        String mensaje = gestor.deshacer();
        System.out.println(mensaje == null ? "No hay acciones para deshacer." : mensaje);
    }

    private static void cargarEjemplos() {
        LocalDate hoy = LocalDate.now();
        gestor.registrar("Estudiar para la PC", Prioridad.ALTA, hoy.plusDays(3));
        gestor.registrar("Comprar utiles", Prioridad.BAJA, hoy.plusDays(10));
        gestor.registrar("Subir proyecto a GitHub", Prioridad.ALTA, hoy.plusDays(1));
        gestor.registrar("Preparar PPT", Prioridad.MEDIA, hoy.plusDays(5));
        gestor.registrar("Pagar internet", Prioridad.MEDIA, hoy.minusDays(1));
        System.out.println("Se cargaron 5 tareas de ejemplo.");
    }

    private static void mostrarLista(String titulo, ListaEnlazada<Tarea> lista) {
        System.out.println("--- " + titulo + " (" + lista.tamanio() + ") ---");
        if (lista.estaVacia()) {
            System.out.println("No hay tareas.");
            return;
        }
        for (Tarea t : lista) {
            System.out.println(t);
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) return texto;
            System.out.println("El texto no puede estar vacio.");
        }
    }

    private static Prioridad leerPrioridad() {
        while (true) {
            System.out.print("Prioridad (1=ALTA, 2=MEDIA, 3=BAJA): ");
            Prioridad prioridad = convertirPrioridad(entrada.nextLine().trim());
            if (prioridad != null) return prioridad;
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            LocalDate fecha = convertirFecha(entrada.nextLine().trim());
            if (fecha != null) return fecha;
        }
    }

    private static Prioridad convertirPrioridad(String texto) {
        switch (texto) {
            case "1": return Prioridad.ALTA;
            case "2": return Prioridad.MEDIA;
            case "3": return Prioridad.BAJA;
            case "": return null;
            default:
                System.out.println("Prioridad no valida: usa 1, 2 o 3.");
                return null;
        }
    }

    private static LocalDate convertirFecha(String texto) {
        if (texto.isEmpty()) return null;
        try {
            return LocalDate.parse(texto, FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            System.out.println("Fecha no valida. Ejemplo: 15/12/2026");
            return null;
        }
    }
}
