package ExamenFinal121;

import com.google.gson.Gson;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Consultorio {

    private String consultas;
    private String medicos;

    public Consultorio(String consultas, String medicos) {
        this.consultas = consultas;
        this.medicos = medicos;
    }

    public void registroInicial() {
        try {
            Gson gson = new Gson();

            List<Medico> listaMed = new ArrayList<>();
            listaMed.add(new Medico(1, "Julian", "Alvarez", 5));
            listaMed.add(new Medico(2, "Federico", "Valverde", 8));
            listaMed.add(new Medico(3, "Carlos", "Quispe", 3));

            String cadMed = gson.toJson(listaMed);
            FileWriter wMed = new FileWriter(this.medicos);
            wMed.write(cadMed);
            wMed.close();

            List<Consulta> listaCon = new ArrayList<>();
            listaCon.add(new Consulta(111, "Andrea",   "Galarza", 1, 25, "diciembre", 2025));
            listaCon.add(new Consulta(112, "Ignacio",  "Fernandez",  1,  1, "enero",     2026));
            listaCon.add(new Consulta(113, "Rosa",  "Meneces", 1, 10, "marzo",     2025));

            listaCon.add(new Consulta(114, "Pedro", "esteban", 2, 19, "julio",     2025));
            listaCon.add(new Consulta(115, "Ceci",  "flores", 2,  5, "abril",     2025));
            listaCon.add(new Consulta(116, "Mario", "quispe", 2, 25, "diciembre", 2025));

            listaCon.add(new Consulta(111, "Andrea",   "Galarza", 2, 8, "mayo", 2025));
            listaCon.add(new Consulta(111, "Andrea",   "Galarza", 1, 12, "septiembre", 2025));
            listaCon.add(new Consulta(111, "Andrea",   "Galarza", 1, 13, "diciembre", 2025));

            String cadCon = gson.toJson(listaCon);
            FileWriter wCon = new FileWriter(this.consultas);
            wCon.write(cadCon);
            wCon.close();

            System.out.println("Alta inicial realizada");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Medico> mostrarMedicos() throws IOException {
        Gson gson = new Gson();
        Reader reader = Files.newBufferedReader(Paths.get(this.medicos));
        Medico[] arr = gson.fromJson(reader, Medico[].class);
        reader.close();

        List<Medico> lista = new ArrayList<>();
        if (arr != null) {
            for (Medico m : arr) lista.add(m);
        }
        return lista;
    }

    private List<Consulta> mostrarConsultas() throws IOException {
        Gson gson = new Gson();
        Reader reader = Files.newBufferedReader(Paths.get(this.consultas));
        Consulta[] arr = gson.fromJson(reader, Consulta[].class);
        reader.close();

        List<Consulta> lista = new ArrayList<>();
        if (arr != null) {
            for (Consulta c : arr) lista.add(c);
        }
        return lista;
    }

    private void escribirMedicos(List<Medico> lista) throws IOException {
        Gson gson = new Gson();
        FileWriter w = new FileWriter(this.medicos);
        w.write(gson.toJson(lista));
        w.close();
    }

    private void escribirConsultas(List<Consulta> lista) throws IOException {
        Gson gson = new Gson();
        FileWriter w = new FileWriter(this.consultas);
        w.write(gson.toJson(lista));
        w.close();
    }

    public void bajaMedico(String nombreX, String apellidoY) {
        try {
            List<Medico> listaMed = mostrarMedicos();
            Integer idBorrar = null;

            Iterator<Medico> itM = listaMed.iterator();
            while (itM.hasNext()) {
                Medico m = itM.next();
                if (m.getNombreMed().equals(nombreX)
                        && m.getApellidoMed().equals(apellidoY)) {
                    idBorrar = m.getIdMed();
                    itM.remove();
                    break;
                }
            }

            if (idBorrar == null) {
                System.out.println("no se encontro el medico...");
                return;
            }

            escribirMedicos(listaMed);

            List<Consulta> listaCon = mostrarConsultas();
            Iterator<Consulta> itC = listaCon.iterator();
            while (itC.hasNext()) {
                Consulta c = itC.next();
                if (c.getIdMed() == idBorrar) {
                    itC.remove();
                }
            }
            escribirConsultas(listaCon);

            System.out.println("medico y sus consultas fueron dados de baja...");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void cambiarConsulta() {
        try {
            List<Consulta> listaCon = mostrarConsultas();

            for (Consulta c : listaCon) {
                boolean esNavidad =
                        c.getDia() == 25 && c.getMes().equals("diciembre");
                boolean esAnioNuevo =
                        c.getDia() == 1 && c.getMes().equals("enero");

                if (esNavidad || esAnioNuevo) {
                    c.setDia(c.getDia() + 1);
                }
            }

            escribirConsultas(listaCon);
            System.out.println("La cunsulta fue cambiada de dia.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void mostrarTodo() {
        try {
            System.out.println(" Medicos ");
            for (Medico m : mostrarMedicos()) m.mostrar();
            System.out.println(" Consultas");
            for (Consulta c : mostrarConsultas()) c.mostrar();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}