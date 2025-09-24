package Ejercicio3.ejercicio1;

public abstract class Empleado {
    String nombre;
    Empleado(String nombre) {
        this.nombre = nombre;
    }
    public abstract double CalcularSalarioMensual();
    public String toString(){
        return "nombre: " + nombre;
    }
    public Empleado(){
        super();
    }
}
