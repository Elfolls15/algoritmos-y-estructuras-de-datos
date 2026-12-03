import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;

public class ColaPrioridad {
    private Tarea[] heap = new Tarea[10];
    private int tamanio;
    private final Comparator<Tarea> criterio;

    public ColaPrioridad(Comparator<Tarea> criterio) {
        this.criterio = criterio;
    }

    public ColaPrioridad() {
        this(Ordenador.POR_PRIORIDAD);
    }

    public void insertar(Tarea tarea) {
        if (tamanio == heap.length) {
            heap = Arrays.copyOf(heap, tamanio * 2);
        }
        heap[tamanio] = tarea;
        subir(tamanio);
        tamanio++;
    }

    public Tarea extraer() {
        if (estaVacia()) {
            throw new NoSuchElementException("La cola de prioridad esta vacia");
        }
        Tarea primera = heap[0];
        tamanio--;
        heap[0] = heap[tamanio];
        heap[tamanio] = null;
        if (tamanio > 0) {
            bajar(0);
        }
        return primera;
    }

    public Tarea verSiguiente() {
        if (estaVacia()) {
            throw new NoSuchElementException("La cola de prioridad esta vacia");
        }
        return heap[0];
    }

    public boolean estaVacia() { return tamanio == 0; }

    public int tamanio() { return tamanio; }

    private void subir(int i) {
        while (i > 0) {
            int padre = (i - 1) / 2;
            if (criterio.compare(heap[i], heap[padre]) >= 0) break;
            intercambiar(i, padre);
            i = padre;
        }
    }

    private void bajar(int i) {
        while (true) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            int menor = i;
            if (izq < tamanio && criterio.compare(heap[izq], heap[menor]) < 0) menor = izq;
            if (der < tamanio && criterio.compare(heap[der], heap[menor]) < 0) menor = der;
            if (menor == i) break;
            intercambiar(i, menor);
            i = menor;
        }
    }

    private void intercambiar(int i, int j) {
        Tarea temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}
