package ExamenParcial2.Teleferico;

import java.util.ArrayList;

public class MiTeleferico {
    private ArrayList<Linea> lineas = new ArrayList<>();
    private float cantidadIngresos;

    public void agregarLinea(Linea l) {
        lineas.add(l);
    }

    public void mostrarIngresos() {
        for (Linea l : lineas) {
            System.out.println("Color de linea  " + l + " ingreso: " + l.calcularIngresoTotal());
        }
    }
    public MiTeleferico( ArrayList<Linea> lineas, float cantidadIngresos) {
        this.lineas = lineas;
        this.cantidadIngresos = cantidadIngresos;

    }
    public MiTeleferico() {
        this.cantidadIngresos = 0;
        this.lineas = new ArrayList<>();
    }
}
