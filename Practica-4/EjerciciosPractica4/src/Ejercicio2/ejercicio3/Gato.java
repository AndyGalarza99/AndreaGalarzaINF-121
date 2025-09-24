package Ejercicio2.ejercicio3;

class Gato extends Animal {
    @Override
    public String sonido() {
        return "¡Miau!";
    }

    @Override
    public String comoSeDesplaza() {
        return "Camina y salta";
    }
}