package ExamenParcial2.Teleferico;

import java.util.ArrayList;

public class Linea {

    private String color;
    private ArrayList<Persona> filaPersonas = new ArrayList<>();
    private ArrayList<Cabina> cabinas = new ArrayList<>();
    private int cantidadCabinas;

    public Linea(String color) {
        this.color = color;
    }

    public boolean agregarPersona(Persona p, int nroCabina) {
        if (nroCabina < 0 || nroCabina >= cabinas.size()) return false;
        return cabinas.get(nroCabina).agregarPersona(p);
    }

    public void agregarCabina(Cabina c) {
        cabinas.add(c);
    }


    public double calcularIngresoTotal() {
        double total = 0;
        for (Cabina c : cabinas) {
            for (Persona p : c.getPersonaAbordo()) {
                if (esTarifaPreferencial(p)) total += 1.50;
                else total += 3;
            }
        }
        return total;
    }

    private boolean esTarifaPreferencial(Persona p) {
        float edad = p.getEdad();
        if (edad  < 25 || edad > 60){
            return true;
        } else
            return false;

    }
}


