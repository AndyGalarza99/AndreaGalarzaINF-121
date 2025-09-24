package Ejercicio2.ejercicio3;

import java.util.ArrayList;

public class Ejercicio3Main {
    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<>();
        animales.add(new Perro());
        animales.add(new Serpiente());
        animales.add(new Gato());
        animales.add(new Pajaro());

        System.out.println(" lista de Animales ");
        for (Animal a : animales) {
            System.out.println(a.getClass().getSimpleName() +
                    " sonido: " + a.sonido());
            System.out.println(a.getClass().getSimpleName() +
                    " se desplaza: " + a.comoSeDesplaza());
        }
    }
}