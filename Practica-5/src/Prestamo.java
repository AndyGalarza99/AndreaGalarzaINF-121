import java.time.LocalDate;
class Prestamo {
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaDevolucion;
    private final Estudiante estudiante;
    private final Libro libro;

    public Prestamo(Estudiante estudiante, Libro libro) {
        this.estudiante = estudiante;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = fechaPrestamo.plusDays(7);
    }

    public void mostrarInfo() {
        System.out.println("Préstamo → Estudiante: " + estudiante.getNombre()
                + " | Libro: \"" + libro.getTitulo() + "\""
                + " | Prestado: " + fechaPrestamo
                + " | Devolución: " + fechaDevolucion);
    }
}