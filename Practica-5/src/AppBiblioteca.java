public class AppBiblioteca {

    public static void main(String[] args) {
        // Autores
        Autor garcia = new Autor("Gabriel García Marquez", "Colombia");
        Autor llosa  = new Autor("Mario Vargas Llosa", "Peru");

        // Libros
        Libro cien = new Libro("Cien años de soledad", "978-0307474728")
                .agregarPagina(1, "Muchos años despues, frente al peloton de fusilamiento…")
                .agregarPagina(2, "…el coronel Aureliano Buendía haba de recordar…");

        Libro ciudad = new Libro("La ciudad y los perros", "978-8420471839")
                .agregarPagina(1, "El Jaguar miró el reloj y contó los minutos.")
                .agregarPagina(2, "El Colegio Militar Leoncio Prado…");

        // Estudiantes
        Estudiante ana  = new Estudiante("20230001", "Ana Flores");
        Estudiante luis = new Estudiante("20230002", "Luis Pérez");

        // Biblioteca
        Biblioteca bib = new Biblioteca(
                "Biblioteca UMSA",
                java.util.Arrays.asList("Lun", "Mar", "Mié", "Jue", "Vie"),
                "08:30", "18:30"
        );

        // registrar autores y libros existentes
        bib.agregarAutor(garcia);
        bib.agregarAutor(llosa);
        bib.agregarLibro(cien);
        bib.agregarLibro(ciudad);

        // composición Libro→Página
        cien.leer();

        // crear préstamos
        bib.prestarLibro(ana, cien);
        bib.prestarLibro(luis, ciudad);

        // Estado
        bib.mostrarEstado();

        // se eliminan préstamos activos
        bib.cerrarBiblioteca();
        bib.mostrarEstado();
    }
}
