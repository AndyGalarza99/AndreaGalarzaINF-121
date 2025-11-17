package ExamenParcial2.Teleferico;

public class Persona {

    private String nombre;
    private float peso;
    private float edad;

    public Persona(String nombre, float peso, float edad) {
        this.nombre = nombre;
        this.peso = peso;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public float getPeso() {
        return peso;
    }

    public float getEdad() {
        return edad;
    }
}

