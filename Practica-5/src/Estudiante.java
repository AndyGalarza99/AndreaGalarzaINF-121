class Estudiante {
    private final String codigo;
    private final String nombre;

    public Estudiante(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public String getCodigo() { return codigo; }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " (código: " + codigo + ")");
    }
}