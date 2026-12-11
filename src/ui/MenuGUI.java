package ui;

import data.GestorEntidades;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;

import javax.swing.JOptionPane;

public class MenuGUI {

    private GestorEntidades gestor;

    public MenuGUI() {
        gestor = new GestorEntidades();
    }

    public void iniciar() {

        int opcion;

        do {

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            """
                            AGENCIA LLANQUIHUE TOUR

                            1. Agregar Empleado
                            2. Agregar Guía Turístico
                            3. Mostrar Entidades
                            4. Salir
                            """
                    ));

            switch (opcion) {

                case 1:
                    agregarEmpleado();
                    break;

                case 2:
                    agregarGuia();
                    break;

                case 3:
                    JOptionPane.showMessageDialog(
                            null,
                            gestor.obtenerEntidades()
                    );
                    break;

                case 4:
                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado"
                    );
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida"
                    );
            }

        } while (opcion != 4);
    }

    private void agregarEmpleado() {

        String rut = JOptionPane.showInputDialog(
                "Ingrese Rut:");

        String nombre = JOptionPane.showInputDialog(
                "Ingrese Nombre:");

        String cargo = JOptionPane.showInputDialog(
                "Ingrese Cargo:");

        Direccion direccion =
                new Direccion(
                        "Sin calle",
                        "Sin comuna",
                        "Los Lagos");

        Empleado empleado =
                new Empleado(
                        rut,
                        nombre,
                        direccion,
                        cargo);

        gestor.agregarEntidad(empleado);

        JOptionPane.showMessageDialog(
                null,
                "Empleado agregado correctamente");
    }

    private void agregarGuia() {

        String rut = JOptionPane.showInputDialog(
                "Ingrese Rut:");

        String nombre = JOptionPane.showInputDialog(
                "Ingrese Nombre:");

        String especialidad = JOptionPane.showInputDialog(
                "Ingrese Especialidad:");

        Direccion direccion =
                new Direccion(
                        "Sin calle",
                        "Sin comuna",
                        "Los Lagos");

        GuiaTuristico guia =
                new GuiaTuristico(
                        rut,
                        nombre,
                        direccion,
                        especialidad);

        gestor.agregarEntidad(guia);

        JOptionPane.showMessageDialog(
                null,
                "Guía agregado correctamente");
    }
}