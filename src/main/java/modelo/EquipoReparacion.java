/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author Usuario
 */
public abstract class EquipoReparacion {
    private final String codigoOrden;//(String autogenerado, ej. 'ORD-101)
    private String nombreCliente;//String no vacío
    private String fallaReportada; //String mínimo 5 caracteres
    private List<String> estado;//valores: 'RECIBIDO', 'EN_DIAGNOSTICO', 'LISTO_ENTREGA'; inicia siempre en 'RECIBIDO'
    private List<String> urgencia;//'NORMAL', 'PRIORITARIO', 'GARANTIA'
    int horasManoObra; //(int entre 1 y 40)
    private boolean respaldoDatos;
    private boolean limpiezaInterna;
    public int cont = 101;

    public EquipoReparacion(String codigoOrden, String nombreCliente, String fallaReportada, String estado, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {
        this.codigoOrden = "ORD-"+ cont++;
        if(nombreCliente == null || nombreCliente.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        else{
            this.nombreCliente = nombreCliente;
        }
        if(fallaReportada == null || fallaReportada.trim().length()<5){
            throw new IllegalArgumentException("el reporte debe de ser de 5 caracteres o mas");
        }else{
            this.fallaReportada = fallaReportada;
        }
        this.estado.add("RECIBIDO");
        this.estado.add("EN_DIAGNOSTICO");
        this.estado.add("LISTO_ENTREGA");
        this.urgencia.add("NORMAL");
        this.urgencia.add("PRIORITARIO");
        this.urgencia.add("GARANTIA");
        if(horasManoObra < 1 || horasManoObra > 40)
        {
            throw new IllegalArgumentException("el numero de horas debe de estar entre 1 y 40");
        }
        else{
        this.horasManoObra = horasManoObra;
        }
        this.respaldoDatos = true;
        this.limpiezaInterna = true;
    }
    
    //Metodos abstractos
    public abstract double calcularPresupuesto();
    
    public abstract String getEspecificacionTecnica();
}
