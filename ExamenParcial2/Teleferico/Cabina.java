package ExamenParcial2.Teleferico;

import java.util.ArrayList;

public class Cabina {

    private int nroCabina;

    private ArrayList<Persona> personaAbordo = new ArrayList<>();

    private float capacidadPeso = 850;

    public ArrayList<Persona> getPersonaAbordo() {
        return personaAbordo;
    }
    public Cabina(int nroCabina) {
        this.nroCabina = nroCabina;
    }

    public boolean agregarPersona(Persona p) {
        if (personaAbordo.size() < 10 && pesoActual() + p.getPeso() <= capacidadPeso) {
            personaAbordo.add(p);
            return true;
        }
        return false;
    }

    private float pesoActual() {
        float suma = 0;
        for (Persona p : personaAbordo) suma += p.getPeso();
        return suma;
    }
}
