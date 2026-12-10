package com.TRABAJO_RamónRomeroRomero.main;

import com.TRABAJO_RamónRomeroRomero.modelo.*;

public class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager("PM-01", "Ramon Romero", 60.0, true, 300.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("SR-01", "Hugo Lopez", 48.0, true, 0.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("JR-01", "Jaime Ruiz", 22.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("JR-02", "Mario Ruiz", 22.0, true, senior);
        ProyectoSoftware alfa = new ProyectoSoftware("Proyecto Alfa", "Logistica Global S.A.", 4500.0, pm);
        ProyectoSoftware beta = new ProyectoSoftware("Proyecto Beta", "Comercial Beta S.L.", 3200.0, pm);
        alfa.agregarEmpleado(senior);
        beta.agregarEmpleado(senior);
        alfa.agregarEmpleado(junior1);
        boolean segundaAsignacion = beta.agregarEmpleado(junior1);
        System.out.println("Comprobacion de bloqueo Junior en Beta: "
                + (!segundaAsignacion && junior1.getProyectoAsignado() == alfa));
        beta.agregarEmpleado(junior2);
        Tarea a1 = new Tarea("T-101", "Modelo de Datos", 10);
        a1.asignarEmpleado(senior);
        a1.imputarHoras(10);
        a1.finalizar();
        alfa.agregarTarea(a1);
        Tarea a2 = new Tarea("T-102", "API REST Auth", 15);
        a2.asignarEmpleado(junior1);
        a2.imputarHoras(8);
        alfa.agregarTarea(a2);
        Tarea a3 = new Tarea("T-103", "Frontend UI", 12);
        a3.asignarEmpleado(pm);
        alfa.agregarTarea(a3);
        Tarea b1 = new Tarea("T-201", "Diseno de catalogo", 8);
        b1.asignarEmpleado(senior);
        b1.imputarHoras(8);
        b1.finalizar();
        beta.agregarTarea(b1);
        Tarea b2 = new Tarea("T-202", "Integracion de pagos", 20);
        b2.asignarEmpleado(junior2);
        b2.imputarHoras(6);
        beta.agregarTarea(b2);
        alfa.generarInforme();
        beta.generarInforme();
        System.out.println("Aprobacion presupuestaria Alfa: " + pm.aprobarPresupuesto(alfa));
        System.out.println("Riesgo Beta: " + pm.evaluarRiesgoProyecto(beta));
    }
}
