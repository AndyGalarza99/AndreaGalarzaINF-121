package Ejercicio2.ejercicio3;

class Serpiente extends Animal {
    @Override
    public String sonido() {
        return "¡Sssss!";
    }

    @Override
    public String comoSeDesplaza() {
        return "Se arrastra por el suelo";
    }
}