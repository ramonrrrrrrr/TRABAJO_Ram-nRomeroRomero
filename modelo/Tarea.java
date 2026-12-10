package com.TRABAJO_RamónRomeroRomero.modelo;

public class Tarea {
    private final String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private EstadoTarea estado;
    private Empleado empleadoAsignado;
    private ProyectoSoftware proyectoPropietario;

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        if (codigo == null || codigo.isBlank() || descripcion == null || descripcion.isBlank())
            throw new IllegalArgumentException("Código y descripción son obligatorios.");
        if (horasEstimadas < 0)
            throw new IllegalArgumentException("Las horas estimadas no pueden ser negativas.");
        this.codigo = codigo.trim();
        this.descripcion = descripcion.trim();
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = EstadoTarea.PENDIENTE;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String d) {
        if (d == null || d.isBlank())
            throw new IllegalArgumentException("Descripción obligatoria.");
        descripcion = d.trim();
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int h) {
        if (h < 0)
            throw new IllegalArgumentException("Horas estimadas negativas.");
        horasEstimadas = h;
    }

    public int getHorasReales() {
        return horasReales;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public ProyectoSoftware getProyectoPropietario() {
        return proyectoPropietario;
    }

    void asociarProyecto(ProyectoSoftware proyecto) {
        if (proyectoPropietario != null && proyectoPropietario != proyecto)
            throw new IllegalStateException("La tarea ya pertenece a otro proyecto.");
        proyectoPropietario = proyecto;
    }

    public void imputarHoras(int horas) {
        if (horas < 0)
            throw new IllegalArgumentException("Las horas imputadas no pueden ser negativas.");
        if (estado == EstadoTarea.FINALIZADA)
            throw new IllegalStateException("No se pueden imputar horas a una tarea finalizada.");
        if (horas == 0)
            return;
        horasReales = Math.addExact(horasReales, horas);
        estado = EstadoTarea.EN_PROCESO;
    }

    public void asignarEmpleado(Empleado emp) {
        if (emp == null)
            throw new IllegalArgumentException("El empleado asignado no puede ser null.");
        if (proyectoPropietario != null && !proyectoPropietario.getEquipoTrabajo().contains(emp))
            throw new IllegalArgumentException("El empleado debe pertenecer al equipo del proyecto.");
        if (!emp.isDisponible() && !(emp instanceof DesarrolladorJunior j && j.getProyectoAsignado() != null))
            throw new IllegalStateException("El empleado no está disponible.");
        empleadoAsignado = emp;
    }

    public void quitarEmpleado() {
        empleadoAsignado = null;
    }

    public void finalizar() {
        if (estado == EstadoTarea.PENDIENTE)
            throw new IllegalStateException("No se puede finalizar una tarea sin iniciar.");
        estado = EstadoTarea.FINALIZADA;
    }

    public double calcularCosteTarea() {
        return empleadoAsignado == null ? 0.0 : empleadoAsignado.calcularCosteJornada(horasReales);
    }
}
