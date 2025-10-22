import java.util.ArrayList;
import java.util.List;

class Biblioteca {
    private final String nombre;
    private final List<Libro> librosDisponibles = new ArrayList<>();
    private final List<Autor> autoresRegistrados = new ArrayList<>();
    private final List<Prestamo> prestamosActivos = new ArrayList<>();
    private final Horario horario;

    public Biblioteca(String nombre, List<String> dias, String abre, String cierra) {
        this.nombre = nombre;
        this.horario = new Horario(dias, abre, cierra);
        System.out.println("¡Biblioteca \"" + nombre + "\" creada con éxito!");
    }

    public void agregarLibro(Libro libro) {
        if (libro != null) {
            librosDisponibles.add(libro);
            System.out.println("+ Libro agregado: \"" + libro.getTitulo() + "\"");
        }
    }

    public void agregarAutor(Autor autor) {
        if (autor != null) {
            autoresRegistrados.add(autor);
            System.out.println("+ Autor registrado: " + autor.getNombre());
        }
    }

    public void prestarLibro(Estudiante estudiante, Libro libro) {
        if (estudiante == null || libro == null) {
            System.out.println("No se puede crear el préstamo: datos incompletos.");
            return;
        }
        Prestamo p = new Prestamo(estudiante, libro);
        prestamosActivos.add(p);
        System.out.println("[OK] Préstamo creado: " + estudiante.getNombre()
                + " ← \"" + libro.getTitulo() + "\"");
    }

    public void mostrarEstado() {
        System.out.println("\n=== Estado de la Biblioteca: " + nombre + " ===");
        System.out.println("Horario:");
        horario.mostrarHorario();

        System.out.println("\nLibros (" + librosDisponibles.size() + "):");
        for (Libro l : librosDisponibles) {
            System.out.println(" - " + l.getTitulo() + " (ISBN " + l.getIsbn() + ")");
        }

        System.out.println("\nAutores (" + autoresRegistrados.size() + "):");
        for (Autor a : autoresRegistrados) a.mostrarInfo();

        System.out.println("\nPréstamos activos (" + prestamosActivos.size() + "):");
        for (Prestamo p : prestamosActivos) p.mostrarInfo();
        System.out.println("===============================================");
    }

    public void cerrarBiblioteca() {
        System.out.println("\n[Cierre] La biblioteca \"" + nombre + "\" ha cerrado. Se cancelan los préstamos.");
        prestamosActivos.clear();
    }

    public static class Horario {
        private final List<String> diasApertura;
        private final String horaApertura;
        private final String horaCierre;

        public Horario(List<String> diasApertura, String horaApertura, String horaCierre) {
            this.diasApertura = new ArrayList<>(diasApertura);
            this.horaApertura = horaApertura;
            this.horaCierre = horaCierre;
        }

        public void mostrarHorario() {
            System.out.println(" - Días: " + String.join(", ", diasApertura));
            System.out.println(" - Abre: " + horaApertura + " | Cierra: " + horaCierre);
        }
    }
}