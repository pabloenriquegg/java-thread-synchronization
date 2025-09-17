# Java Thread Synchronization

Proyecto de la asignatura **Diseño y Administración Avanzada de Bases de Datos** (actividad individual evaluable 2).  
Implementación en **Java** de ejercicios de concurrencia y sincronización de hilos.

## Contenido
- Carpeta `src/` con las clases Java que implementan distintos ejercicios de concurrencia:
  - Creación de hilos con `Thread` y `Runnable`.
  - Uso de `synchronized`, `wait()` y `notify()`.
  - Problema productor–consumidor.
  - Ejemplos de coordinación entre múltiples hilos.

- Documento `docs/Actividad_individual_2.pdf` con la explicación del enunciado y resolución de los ejercicios.

## Estructura
java-thread-synchronization/
│── README.md
│── .gitignore
│── src/
│   ├── Ejercicio1.java
│   ├── Ejercicio2.java
│   └── ...
└── docs/
    └── Actividad_individual_2.pdf


## Ejecución
Compilar desde la carpeta `src`:

```bash
javac *.java
