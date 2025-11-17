package ExamenParcial2.Teleferico;

public class Main {
    public static void main(String[] args) {

        Linea roja = new Linea("Roja");
        Linea amarilla = new Linea("Amarilla");
        Linea verde = new Linea("Verde");

        MiTeleferico mt = new MiTeleferico();
        mt.agregarLinea(roja);
        mt.agregarLinea(amarilla);
        mt.agregarLinea(verde);

        Cabina c1 = new Cabina(1);
        Cabina c2 = new Cabina(2);

        roja.agregarCabina(c1);
        roja.agregarCabina(c2);

        Persona p1 = new Persona("Andrea", 30,10);
        Persona p2 = new Persona("Ignacio", 70,50);

        roja.agregarPersona(p1, 0);
        verde.agregarPersona(p2, 1);

        System.out.println("Ingreso Linea Roja: " + roja.calcularIngresoTotal() + " Bs");
        System.out.println("Ingreso Linea Amarilla: " + amarilla.calcularIngresoTotal() + " Bs");
        System.out.println("Ingreso Lnea Verde: " + verde.calcularIngresoTotal() + " Bs");

    }
}
