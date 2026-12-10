package com.TRABAJO_RamónRomeroRomero.modelo;

import java.util.Objects;

public abstract class Empleado {
    protected String idEmpleado;
    protected String nombre;
    protected double tarifaHora;
    protected boolean disponible;

    protected Empleado(String idEmpleado, String nombre, double tarifaHora, boolean disponible) {
        setIdEmpleado(idEmpleado);
        setNombre(nombre);
        setTarifaHora(tarifaHora);
        this.disponible = disponible;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = textoObligatorio(idEmpleado, "idEmpleado");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = textoObligatorio(nombre, "nombre");
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        if (!Double.isFinite(tarifaHora) || tarifaHora < 0)
            throw new IllegalArgumentException("La tarifa debe ser finita y no negativa.");
        this.tarifaHora = tarifaHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public double calcularCosteJornada(int horas) {
        validarHoras(horas);
        return horas * tarifaHora;
    }

    public abstract void mostrarFicha();

    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);

    protected static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.isBlank())
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        return valor.trim();
    }

    protected static void validarHoras(int horas) {
        if (horas < 0)
            throw new IllegalArgumentException("Las horas no pueden ser negativas.");
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Empleado e && idEmpleado.equals(e.idEmpleado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmpleado);
    }
}
