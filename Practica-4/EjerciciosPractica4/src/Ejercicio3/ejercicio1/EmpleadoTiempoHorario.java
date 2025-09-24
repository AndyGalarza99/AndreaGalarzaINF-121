package Ejercicio3.ejercicio1;

public class EmpleadoTiempoHorario extends Empleado {
    private double horasTrabajadas;
    private double tarifaPorHora;

    public EmpleadoTiempoHorario(String nombre, double horasTrabajadas, double tarifaPorHora) {
        super(nombre);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public double CalcularSalarioMensual() {
        return horasTrabajadas * tarifaPorHora;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Horas trabajadas: " + horasTrabajadas +
                ", Tarifa por hora: " + tarifaPorHora +
                ", Salario mensual: " + CalcularSalarioMensual();
    }
}
