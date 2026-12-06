/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class Smartphone extends EquipoReparacion{
    String sistemaOperativo;
    boolean cambioPantalla;

    public Smartphone(String codigoOrden, String nombreCliente, String fallaReportada, Estado estado, Urgencia urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, String sistemaOperativo, boolean cambioPantalla) {
        super(codigoOrden, nombreCliente, fallaReportada, estado, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        this.sistemaOperativo = sistemaOperativo;
        this.cambioPantalla = cambioPantalla;
    }

    @Override
    public double calcularPresupuesto() {
       double subtotal = 250 * getHorasManoObra();

    if (cambioPantalla) {
        subtotal += 1800;
    }

    subtotal += calcularServiciosAdicionales();

    return aplicarUrgencia(subtotal);
}
    @Override
    public String getEspecificacionTecnica() {
        return "Sistema operativo: " + sistemaOperativo
            + ", cambio de pantalla: " + cambioPantalla;
    }
}
