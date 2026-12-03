import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarea {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static int contador = 0;

    private final int id;
    private String titulo;
    private Prioridad prioridad;
    private LocalDate fechaLimite;
    private boolean completada;

    public Tarea(String titulo, Prioridad prioridad, LocalDate fechaLimite) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio");
        }
        if (prioridad == null || fechaLimite == null) {
            throw new IllegalArgumentException("Prioridad y fecha limite son obligatorias");
        }
        this.id = ++contador;
        this.titulo = titulo.trim();
        this.prioridad = prioridad;
        this.fechaLimite = fechaLimite;
        this.completada = false;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public Prioridad getPrioridad() { return prioridad; }
    public LocalDate getFechaLimite() { return fechaLimite; }
    public boolean isCompletada() { return completada; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio");
        }
        this.titulo = titulo.trim();
    }

    public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }
    public void setFechaLimite(LocalDate fechaLimite) { this.fechaLimite = fechaLimite; }

    public void marcarCompletada() { this.completada = true; }
    public void marcarPendiente() { this.completada = false; }

    @Override
    public String toString() {
        return String.format("#%d | %-25s | %-5s | vence %s | %s",
                id, titulo, prioridad, fechaLimite.format(FORMATO),
                completada ? "COMPLETADA" : "PENDIENTE");
    }
}
