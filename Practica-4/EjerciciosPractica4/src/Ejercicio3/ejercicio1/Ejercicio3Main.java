package Ejercicio3.ejercicio1;

import java.util.Scanner;

public class Ejercicio3Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Empleado[] empleados = new Empleado[5];

        for (int i = 0; i < 3; i++) {
            System.out.println("ingrese el nombre del empleado tiempo completo " + (i+1) + ": ");
            String nombre = sc.nextLine();
            System.out.println("ingrese el salario anual: ");
            double salarioAnual = sc.nextDouble();
            sc.nextLine();
            empleados[i] = new EmpleadoTiempoCompleto(nombre, salarioAnual);
        }

        for (int i = 3; i < 5; i++) {
            System.out.println("ingrese el nombre del empleado por horas " + (i-2) + ": ");
            String nombre = sc.nextLine();
            System.out.println("ingrese las horas trabajadas: ");
            double horas = sc.nextDouble();
            System.out.println("ingrese la tarifa por hora: ");
            double tarifa = sc.nextDouble();
            sc.nextLine();
            empleados[i] = new EmpleadoTiempoHorario(nombre, horas, tarifa);
        }

        System.out.println("lista de empleados ");
        for (Empleado e : empleados) {
            System.out.println(e.toString());
        }

        sc.close();
    }
}
