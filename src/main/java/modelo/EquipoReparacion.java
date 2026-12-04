/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public abstract class EquipoReparacion {
    private String codigoOrden;//(String autogenerado, ej. 'ORD-101)
    private String nombreCliente;//String no vacío
    private String fallaReportada; //String mínimo 5 caracteres
    private String estado;//valores: 'RECIBIDO', 'EN_DIAGNOSTICO', 'LISTO_ENTREGA'; inicia siempre en 'RECIBIDO'
    private String urgencia;//'NORMAL', 'PRIORITARIO', 'GARANTIA'
    private int horasManoObra; //(int entre 1 y 40)
    private boolean respaldoDatos;
    private boolean limpiezaInterna;

    public EquipoReparacion(String codigoOrden, String nombreCliente, String fallaReportada, String estado, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {
        this.codigoOrden = codigoOrden;
        if(nombreCliente == null){
            nombreCliente = "";
        }
        this.nombreCliente = nombreCliente;
        if(fallaReportada.length()<5){
            throw new Error("el reporte debe de ser de 5 caracteres o mas");
        }else{
        }
        this.fallaReportada = fallaReportada;
        this.estado = "RECIBIDO";
        this.urgencia = urgencia;
        this.horasManoObra = horasManoObra;
        this.respaldoDatos = respaldoDatos;
        this.limpiezaInterna = limpiezaInterna;
    }
    
    //Metodos abstractos
    public abstract double calcularPresupuesto();
    
    public abstract String getEspecificacionTecnica();
}
