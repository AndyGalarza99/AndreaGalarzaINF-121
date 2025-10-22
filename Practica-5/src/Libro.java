import java.util.ArrayList;
import java.util.List;

class Libro {
    private final String titulo;
    private final String isbn;
    private final List<Pagina> paginas = new ArrayList<>();

    public Libro(String titulo, String isbn) {
        this.titulo  = titulo;
        this.isbn    = isbn;
    }

    public String getTitulo() { return titulo; }
    public String getIsbn()   { return isbn;   }

    public Libro agregarPagina(int numero, String contenido) {
        paginas.add(new Pagina(numero, contenido));
        return this;
    }

    public void leer() {
        System.out.println("\n[Lectura] \"" + titulo + "\" (ISBN " + isbn + ")");
        for (Pagina p : paginas) {
            p.mostrarContenido();
        }
    }

    public static class Pagina {
        private final int numero;
        private final String contenido;

        public Pagina(int numero, String contenido) {
            this.numero = numero;
            this.contenido = contenido;
        }

        public void mostrarContenido() {
            System.out.println(" - Página " + numero + ": " + contenido);
        }
    }
}