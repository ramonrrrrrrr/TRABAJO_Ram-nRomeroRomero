package com.TRABAJO_RamónRomeroRomero.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProyectoSoftware {
    private final String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private final ProjectManager managerResponsable;
    private final List<Empleado> equipoTrabajo = new ArrayList<>();
    private final List<Tarea> listaTareas = new ArrayList<>();

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo,
            ProjectManager managerResponsable) {
        if (nombreProyecto == null || nombreProyecto.isBlank() || cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("Nombre de proyecto y cliente son obligatorios.");
        }
        if (!Double.isFinite(presupuestoMaximo) || presupuestoMaximo < 0) {
            throw new IllegalArgumentException("Presupuesto no valido.");
        }
        if (managerResponsable == null) {
            throw new IllegalArgumentException("Todo proyecto debe tener un manager responsable.");
        }

        this.nombreProyecto = nombreProyecto.trim();
        this.cliente = cliente.trim();
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;

        if (!managerResponsable.puedeAsignarseAProyecto(managerResponsable.getListaProyectosLiderados().size())) {
            throw new IllegalStateException("Manager no disponible.");
        }

        equipoTrabajo.add(managerResponsable);
        managerResponsable.registrarProyecto(this);
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String c) {
        if (c == null || c.isBlank()) {
            throw new IllegalArgumentException("Cliente obligatorio.");
        }
        cliente = c.trim();
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public void setPresupuestoMaximo(double p) {
        if (!Double.isFinite(p) || p < 0) {
            throw new IllegalArgumentException("Presupuesto no valido.");
        }
        presupuestoMaximo = p;
    }

    public ProjectManager getManagerResponsable() {
        return managerResponsable;
    }

    public List<Empleado> getEquipoTrabajo() {
        return Collections.unmodifiableList(equipoTrabajo);
    }

    public List<Tarea> getListaTareas() {
        return Collections.unmodifiableList(listaTareas);
    }

    public boolean agregarEmpleado(Empleado emp) {
        if (emp == null) {
            throw new IllegalArgumentException("Empleado no puede ser null.");
        }
        if (equipoTrabajo.contains(emp)) {
            return false;
        }
        if (emp instanceof ProjectManager) {
            ProjectManager pm = (ProjectManager) emp;
            if (pm != managerResponsable) {
                throw new IllegalArgumentException("El proyecto solo admite a su manager responsable.");
            }
            return false;
        }
        if (emp instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) emp;
            int proyectosActuales = 0;
            if (junior.getProyectoAsignado() != null) {
                proyectosActuales = 1;
            }
            if (!junior.puedeAsignarseAProyecto(proyectosActuales)) {
                String nombreOtro = "otro proyecto";
                if (junior.getProyectoAsignado() != null) {
                    nombreOtro = junior.getProyectoAsignado().getNombreProyecto();
                }
                System.out.println("Aviso: El DesarrolladorJunior " + junior.getNombre()
                        + " ya esta asignado a " + nombreOtro + " y no puede entrar en otro proyecto.");
                return false;
            }
            equipoTrabajo.add(emp);
            junior.vincularProyecto(this);
            return true;
        }
        if (emp instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) emp;
            if (!senior.puedeAsignarseAProyecto(senior.getListaProyectos().size())) {
                throw new IllegalStateException("Senior no disponible.");
            }
            equipoTrabajo.add(emp);
            senior.registrarProyecto(this);
            return true;
        }
        throw new IllegalArgumentException("Tipo de empleado no admitido.");
    }

    public boolean quitarEmpleado(Empleado emp) {
        if (emp == null || emp == managerResponsable || !equipoTrabajo.remove(emp)) {
            return false;
        }
        if (emp instanceof DesarrolladorJunior) {
            ((DesarrolladorJunior) emp).vincularProyecto(null);
        }
        if (emp instanceof DesarrolladorSenior) {
            ((DesarrolladorSenior) emp).retirarProyecto(this);
        }
        for (Tarea t : listaTareas) {
            if (t.getEmpleadoAsignado() != null && t.getEmpleadoAsignado().equals(emp)) {
                t.quitarEmpleado();
            }
        }
        return true;
    }

    public boolean agregarTarea(Tarea tarea) {
        if (tarea == null) {
            throw new IllegalArgumentException("Tarea no puede ser null.");
        }
        for (Tarea t : listaTareas) {
            if (t.getCodigo().equals(tarea.getCodigo())) {
                return false;
            }
        }
        if (tarea.getProyectoPropietario() != null && tarea.getProyectoPropietario() != this) {
            throw new IllegalStateException("La tarea ya pertenece a otro proyecto.");
        }
        if (tarea.getEmpleadoAsignado() != null && !equipoTrabajo.contains(tarea.getEmpleadoAsignado())) {
            throw new IllegalArgumentException("El responsable de la tarea debe pertenecer al equipo del proyecto.");
        }
        tarea.asociarProyecto(this);
        listaTareas.add(tarea);
        return true;
    }

    public double calcularCosteTotal() {
        double total = 0;
        for (Tarea t : listaTareas) {
            total += t.calcularCosteTarea();
        }
        return total;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty()) {
            return 0.0;
        }
        int terminadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado() == EstadoTarea.FINALIZADA) {
                terminadas++;
            }
        }
        return (100.0 * terminadas) / listaTareas.size();
    }

    public String getEstadoProyecto() {
        if (listaTareas.isEmpty()) {
            return "SIN TAREAS";
        }
        double p = calcularProgreso();
        if (p >= 100) {
            return "COMPLETADO";
        } else if (p > 0) {
            return "EN CURSO";
        } else {
            return "PENDIENTE";
        }
    }

    public List<String> obtenerAdvertencias() {
        List<String> advertencias = new ArrayList<>();
        double coste = calcularCosteTotal();
        if (coste > presupuestoMaximo) {
            advertencias.add("Presupuesto excedido en " + (coste - presupuestoMaximo) + " euros.");
        }
        for (Tarea t : listaTareas) {
            if (t.getEmpleadoAsignado() == null) {
                advertencias.add("La tarea " + t.getCodigo() + " no tiene empleado asignado.");
            }
        }
        return advertencias;
    }

    public String generarInforme() {
        String informe = "\n--- INFORME DEL PROYECTO ---\n"
                + "Proyecto: " + nombreProyecto + "\n"
                + "Manager: " + managerResponsable.getNombre() + " (Plus: " + managerResponsable.getPlusGestion()
                + " euros)\n"
                + "Cliente: " + cliente + "\n"
                + "Estado: " + getEstadoProyecto() + " (" + calcularProgreso() + "%)\n"
                + "\nEquipo asignado:\n";

        for (Empleado e : equipoTrabajo) {
            int numProyectos = 0;
            String rol = "";

            if (e instanceof ProjectManager) {
                rol = "Project Manager";
                numProyectos = ((ProjectManager) e).getListaProyectosLiderados().size();
            } else if (e instanceof DesarrolladorSenior) {
                rol = "Dev Senior";
                numProyectos = ((DesarrolladorSenior) e).getListaProyectos().size();
            } else if (e instanceof DesarrolladorJunior) {
                rol = "Dev Junior";
                if (((DesarrolladorJunior) e).getProyectoAsignado() != null) {
                    numProyectos = 1;
                }
            }

            informe += "- [" + e.getIdEmpleado() + "] " + e.getNombre() + " (" + rol + ") - "
                    + e.getTarifaHora() + " euros/h - Proyectos: " + numProyectos + "\n";
        }

        informe += "\nTareas:\n";
        for (Tarea t : listaTareas) {
            String asignado = "Sin asignar";
            if (t.getEmpleadoAsignado() != null) {
                asignado = t.getEmpleadoAsignado().getNombre();
            }

            informe += "- " + t.getCodigo() + ": " + t.getDescripcion()
                    + " | Asignado: " + asignado
                    + " | Horas: " + t.getHorasReales()
                    + " | Estado: " + t.getEstado()
                    + " | Coste: " + t.calcularCosteTarea() + " euros\n";
        }

        double coste = calcularCosteTotal();
        informe += "\nResumen:\n"
                + "- Coste total: " + coste + " euros\n"
                + "- Presupuesto maximo: " + presupuestoMaximo + " euros\n"
                + "- Margen restante: " + (presupuestoMaximo - coste) + " euros\n";

        for (String aviso : obtenerAdvertencias()) {
            informe += "AVISO: " + aviso + "\n";
        }

        informe += "----------------------------\n";
        System.out.println(informe);
        return informe;
    }
}