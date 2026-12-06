/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class ConsolaVideojuegos extends EquipoReparacion{
    int cantidadControles;

    public ConsolaVideojuegos(String codigoOrden, String nombreCliente, String fallaReportada, Estado estado, Urgencia urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, int cantidadControles) {
        super(codigoOrden, nombreCliente, fallaReportada, estado, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        if(cantidadControles < 1 || cantidadControles > 4 ){
            throw new IllegalArgumentException("cantidad invalida de controles");
        }
        else{
            this.cantidadControles = cantidadControles;
        }
    }

    @Override
    public double calcularPresupuesto() {

    double subtotal = (300 * getHorasManoObra())
            + (150 * cantidadControles);

    subtotal += calcularServiciosAdicionales();

    return aplicarUrgencia(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
    return "Cantidad de controles: " + cantidadControles;
    }
}
