package ExamenFinal121;


public class Main {
    public static void main(String[] args) {
        Consultorio cons = new Consultorio("consultas.json", "medicos.json");

        cons.registroInicial();
        cons.mostrarTodo();

        cons.bajaMedico("Julian", "Alvarez");
        cons.mostrarTodo();

        cons.cambiarNavidadAnioNuevo();
        cons.mostrarTodo();
    }
}