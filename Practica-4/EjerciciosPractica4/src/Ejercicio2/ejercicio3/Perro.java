package Ejercicio2.ejercicio3;

class Perro extends Animal {
    @Override
    public String sonido() {
        return "¡Guau!";
    }

    @Override
    public String comoSeDesplaza() {
        return "Camina, corre o salta";
    }
}