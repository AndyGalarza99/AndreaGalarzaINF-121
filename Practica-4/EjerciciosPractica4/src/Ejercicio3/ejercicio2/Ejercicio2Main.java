package Ejercicio3.ejercicio2;

import java.util.Random;

public class Ejercicio2Main {
    public static void main(String[] args) {
        Random random = new Random();

        Figura[] figuras = new Figura[5];

        for (int i = 0; i < figuras.length; i++) {
            int tipo = random.nextInt(2) + 1;
            String color = (tipo == 1) ? "Rojo" : "Azul";

            if (tipo == 1) {
                double lado = random.nextInt(10) + 1;
                figuras[i] = new Cuadrado(color, lado);
            } else {
                double radio = random.nextInt(10) + 1;
                figuras[i] = new Circulo(color, radio);
            }
        }

        System.out.println("lista de Figuras");
        for (Figura f : figuras) {
            System.out.println(f.toString());
            System.out.println("area: " + f.area());
            System.out.println("perimetro: " + f.perimetro());

            if (f instanceof Coloreado) {
                Coloreado c = (Coloreado) f;
                System.out.println("Cómo colorear: " + c.comoColorear());
            }

        }
    }
}