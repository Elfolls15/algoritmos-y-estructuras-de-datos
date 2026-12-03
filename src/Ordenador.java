import java.util.Comparator;

public class Ordenador {
    public static final Comparator<Tarea> POR_FECHA =
            (a, b) -> a.getFechaLimite().compareTo(b.getFechaLimite());

    public static final Comparator<Tarea> POR_PRIORIDAD = (a, b) -> {
        int c = Integer.compare(a.getPrioridad().getPeso(), b.getPrioridad().getPeso());
        if (c != 0) return c;
        c = a.getFechaLimite().compareTo(b.getFechaLimite());
        if (c != 0) return c;
        return Integer.compare(a.getId(), b.getId());
    };

    public static ListaEnlazada<Tarea> ordenar(ListaEnlazada<Tarea> lista, Comparator<Tarea> criterio) {
        Tarea[] arreglo = new Tarea[lista.tamanio()];
        int i = 0;
        for (Tarea t : lista) {
            arreglo[i++] = t;
        }

        mergeSort(arreglo, new Tarea[arreglo.length], 0, arreglo.length - 1, criterio);

        ListaEnlazada<Tarea> resultado = new ListaEnlazada<>();
        for (Tarea t : arreglo) {
            resultado.agregarAlFinal(t);
        }
        return resultado;
    }

    private static void mergeSort(Tarea[] a, Tarea[] aux, int izq, int der, Comparator<Tarea> criterio) {
        if (izq >= der) return;
        int medio = (izq + der) / 2;
        mergeSort(a, aux, izq, medio, criterio);
        mergeSort(a, aux, medio + 1, der, criterio);
        mezclar(a, aux, izq, medio, der, criterio);
    }

    private static void mezclar(Tarea[] a, Tarea[] aux, int izq, int medio, int der, Comparator<Tarea> criterio) {
        int i = izq;
        int j = medio + 1;
        int k = izq;

        while (i <= medio && j <= der) {
            if (criterio.compare(a[i], a[j]) <= 0) {
                aux[k++] = a[i++];
            } else {
                aux[k++] = a[j++];
            }
        }
        while (i <= medio) aux[k++] = a[i++];
        while (j <= der) aux[k++] = a[j++];

        for (k = izq; k <= der; k++) {
            a[k] = aux[k];
        }
    }
}
