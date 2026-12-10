package com.TRABAJO_RamónRomeroRomero.modelo;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String id, String nombre, double tarifa, boolean disponible, DesarrolladorSenior tutor) {
        super(id, nombre, tarifa, disponible);
        this.tutorAsignado = tutor;
    }

    public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }

    public void setTutorAsignado(DesarrolladorSenior tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    void vincularProyecto(ProyectoSoftware proyecto) {
        this.proyectoAsignado = proyecto;
        this.disponible = (proyecto == null);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible && proyectoAsignado == null && proyectosActuales == 0;
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("%s | %s | Junior | %.2f €/h | tutor: %s | proyectos: %d%n", idEmpleado, nombre, tarifaHora,
                tutorAsignado == null ? "Sin tutor" : tutorAsignado.getNombre(), proyectoAsignado == null ? 0 : 1);
    }
}
