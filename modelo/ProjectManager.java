package com.TRABAJO_RamónRomeroRomero.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private final List<ProyectoSoftware> listaProyectosLiderados = new ArrayList<>();

    public ProjectManager(String id, String nombre, double tarifa, boolean disponible, double plusGestion) {
        super(id, nombre, tarifa, disponible);
        setPlusGestion(plusGestion);
    }

    public double getPlusGestion() {
        return plusGestion;
    }

    public void setPlusGestion(double plus) {
        if (!Double.isFinite(plus) || plus < 0)
            throw new IllegalArgumentException("El plus de gestión debe ser no negativo.");
        plusGestion = plus;
    }

    public List<ProyectoSoftware> getListaProyectosLiderados() {
        return Collections.unmodifiableList(listaProyectosLiderados);
    }

    void registrarProyecto(ProyectoSoftware p) {
        if (!listaProyectosLiderados.contains(p))
            listaProyectosLiderados.add(p);
    }

    void retirarProyecto(ProyectoSoftware p) {
        listaProyectosLiderados.remove(p);
    }

    public boolean aprobarPresupuesto() {
        return listaProyectosLiderados.stream().allMatch(p -> p.calcularCosteTotal() <= p.getPresupuestoMaximo());
    }

    public boolean aprobarPresupuesto(ProyectoSoftware proyecto) {
        if (proyecto == null || proyecto.getManagerResponsable() != this)
            return false;
        return proyecto.calcularCosteTotal() <= proyecto.getPresupuestoMaximo();
    }

    public String evaluarRiesgoProyecto() {
        if (listaProyectosLiderados.isEmpty())
            return "SIN PROYECTOS: no hay riesgo que evaluar";
        boolean alto = listaProyectosLiderados.stream()
                .anyMatch(p -> p.calcularCosteTotal() > p.getPresupuestoMaximo());
        if (alto)
            return "ALTO: al menos un proyecto supera su presupuesto";
        boolean medio = listaProyectosLiderados.stream().anyMatch(
                p -> p.getPresupuestoMaximo() > 0 && p.calcularCosteTotal() / p.getPresupuestoMaximo() >= 0.80);
        return medio ? "MEDIO: al menos un proyecto consume el 80% o más"
                : "BAJO: todos los proyectos están dentro del umbral";
    }

    public String evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
        if (proyecto == null || proyecto.getManagerResponsable() != this)
            throw new IllegalArgumentException("El proyecto no está liderado por este manager.");
        double presupuesto = proyecto.getPresupuestoMaximo(), coste = proyecto.calcularCosteTotal();
        if (coste > presupuesto)
            return "ALTO: presupuesto excedido";
        if (presupuesto > 0 && coste / presupuesto >= 0.80)
            return "MEDIO: consumo igual o superior al 80%";
        return "BAJO: dentro del umbral establecido";
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible && proyectosActuales >= 0;
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("%s | %s | Project Manager | %.2f €/h | plus gestión: %.2f € | proyectos: %d%n", idEmpleado,
                nombre, tarifaHora, plusGestion, listaProyectosLiderados.size());
    }
}
