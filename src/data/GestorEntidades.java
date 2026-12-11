package data;

import model.*;

import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public void mostrarEntidades() {

        for (Registrable entidad : entidades) {

            System.out.println("\n---------------------------");
            System.out.println(entidad.mostrarResumen());

            if (entidad instanceof Empleado) {
                System.out.println("Tipo: Empleado");
            } else if (entidad instanceof GuiaTuristico) {
                System.out.println("Tipo: Guía Turístico");
            } else if (entidad instanceof ColaboradorExterno) {
                System.out.println("Tipo: Colaborador Externo");
            }
        }
    }

    public String obtenerEntidades() {

        String resultado = "";

        for (Registrable entidad : entidades) {

            resultado += entidad.mostrarResumen() + "\n\n";
        }

        if (resultado.isEmpty()) {
            resultado = "No hay entidades registradas";
        }

    return resultado;
    }

}
