package com.TRABAJO_RamónRomeroRomero.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private final List<ProyectoSoftware> listaProyectos = new ArrayList<>();

    public DesarrolladorSenior(String id, String nombre, double tarifa, boolean disponible, double plusEspecialidad) {
        super(id, nombre, tarifa, disponible);
        setPlusEspecialidad(plusEspecialidad);
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plus) {
        if (!Double.isFinite(plus) || plus < 0)
            throw new IllegalArgumentException("El plus de especialidad debe ser no negativo.");
        plusEspecialidad = plus;
    }

    public List<ProyectoSoftware> getListaProyectos() {
        return Collections.unmodifiableList(listaProyectos);
    }

    void registrarProyecto(ProyectoSoftware p) {
        if (!listaProyectos.contains(p))
            listaProyectos.add(p);
    }

    void retirarProyecto(ProyectoSoftware p) {
        listaProyectos.remove(p);
    }

    @Override
    public double calcularCosteJornada(int horas) {
        validarHoras(horas);
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible && proyectosActuales >= 0;
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("%s | %s | Senior | %.2f €/h + %.2f €/h especialidad | proyectos: %d%n", idEmpleado, nombre,
                tarifaHora, plusEspecialidad, listaProyectos.size());
    }
}
