# Gestor de Tareas Personales

Sistema de consola en Java para organizar tareas diarias de estudiantes o trabajadores. Trabajo final del curso AED (Grupo 3). Las estructuras de datos y el algoritmo de ordenamiento están implementados desde cero, sin usar las colecciones de Java.

## Funcionalidades

- Registrar tareas con título, prioridad (alta, media o baja) y fecha límite
- Marcar tareas como completadas, eliminarlas y editarlas
- Mostrar tareas pendientes y completadas
- Ordenar las pendientes por prioridad o por fecha
- Indicar qué tarea realizar primero
- Deshacer la última acción
- Reporte con pendientes, completadas, tareas vencidas y porcentaje de avance

## Estructuras y algoritmos

| Elemento | Archivo | Uso en el sistema |
|---|---|---|
| Lista enlazada | `ListaEnlazada.java` | Guarda las tareas pendientes y las completadas |
| Pila | `Pila.java` | Historial de acciones para deshacer |
| Cola de prioridad (montículo binario) | `ColaPrioridad.java` | Determina la siguiente tarea a realizar |
| Merge Sort | `Ordenador.java` | Ordena las pendientes por prioridad o por fecha |

Otras clases: `Tarea`, `Prioridad`, `Accion`, `Nodo`, `GestorTareas` (lógica del sistema) y `Main` (menú por consola).

## Cómo ejecutarlo

Requiere JDK 11 o superior.

**Con NetBeans:** abrir el proyecto y ejecutar `Main.java`.

**Por terminal**, desde la carpeta `src`:

```
javac *.java
java Main
```

Al iniciar aparece un menú numerado. La opción 11 carga tareas de ejemplo para probar el sistema.
