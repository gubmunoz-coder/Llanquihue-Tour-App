package model;

public class GuiaTuristico extends Persona implements Registrable {

    private String especialidad;

    public GuiaTuristico(String rut,
                         String nombre,
                         Direccion direccion,
                         String especialidad) {

        super(rut, nombre, direccion);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarResumen() {
        return "Guía Turístico: " +
                getNombre() +
                " - Especialidad: " +
                especialidad;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nEspecialidad: " +
                especialidad;
    }
}
