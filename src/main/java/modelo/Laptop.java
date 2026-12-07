/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class Laptop extends EquipoReparacion{
    boolean esGamer;
    boolean requiereRepuestoImportado;

    public Laptop(String codigoOrden, String nombreCliente, String fallaReportada, Estado estado, Urgencia urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, boolean esGamer, boolean requiereRepuestoImportado) {
        super(codigoOrden, nombreCliente, fallaReportada, estado, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        this.esGamer = esGamer;
        this.requiereRepuestoImportado = requiereRepuestoImportado;
    }

    @Override
    public double calcularPresupuesto() {
        double tarifa = 0;
    if(esGamer){
        tarifa = 500;
    }
    else{
        tarifa = 350;
    }

    double subtotal = tarifa * getHorasManoObra();

    if (requiereRepuestoImportado) {
        subtotal += 1200;
    }

    subtotal += calcularServiciosAdicionales();

    return aplicarUrgencia(subtotal);
}

    @Override
    public String getEspecificacionTecnica() {
    return "Es gamer: " + esGamer
            + ", requiere repuesto importado: "
            + requiereRepuestoImportado;
}
}
