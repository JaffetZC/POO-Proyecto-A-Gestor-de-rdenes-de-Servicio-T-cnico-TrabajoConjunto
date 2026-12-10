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
    public enum Estado {
    RECIBIDO,
    EN_DIAGNOSTICO,
    LISTO_ENTREGA
    }
    private Estado estado;
    public enum Urgencia {
    NORMAL,
    PRIORITARIO,
    GARANTIA
    }
    private Urgencia urgencia;//'NORMAL', 'PRIORITARIO', 'GARANTIA'
    private int horasManoObra; //(int entre 1 y 40)

    private boolean respaldoDatos;
    private boolean limpiezaInterna;
    public static int cont = 101;

    public EquipoReparacion(String nombreCliente, String fallaReportada) {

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
        this.estado = Estado.RECIBIDO;
        
        this.codigoOrden = "ORD-"+ cont++;

    }    
    public void setUrgencia(Urgencia urgencia) {
        this.urgencia = urgencia;
    }

    public void setHorasManoObra(int horasManoObra) {
         if(horasManoObra < 1 || horasManoObra > 40)
        {
            throw new IllegalArgumentException("el numero de horas debe de estar entre 1 y 40");
        }else{
        this.horasManoObra = horasManoObra;
        }
    }

    public void setRespaldoDatos(boolean respaldoDatos) {
        this.respaldoDatos = respaldoDatos;
    }

    public void setLimpiezaInterna(boolean limpiezaInterna) {
        this.limpiezaInterna = limpiezaInterna;
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getFallaReportada() {
        return fallaReportada;
    }

    public Estado getEstado() {
        return estado;
    }

    public Urgencia getUrgencia() {
        return urgencia;
    }

    public int getHorasManoObra() {
        return horasManoObra;
    }

    public boolean isRespaldoDatos() {
        return respaldoDatos;
    }

    public boolean isLimpiezaInterna() {
        return limpiezaInterna;
    }

    public int getCont() {
        return cont;
    }
    
    //Metodo para avanzar Estado
    public void avanzarEstado(){
        if(estado == Estado.RECIBIDO){
            estado = Estado.EN_DIAGNOSTICO;
        } else if(estado == Estado.EN_DIAGNOSTICO){
            estado = Estado.LISTO_ENTREGA;
        } else {
            throw new IllegalStateException("La orden ya está lista para entrega.");
        }
    }
    
    //Metodos abstractos
    public abstract double calcularPresupuesto();
    public abstract String getEspecificacionTecnica();
    
    public double calcularServiciosAdicionales(){
        double total = 0;

    if (isRespaldoDatos()) {
        total += 200;
    }

    if (isLimpiezaInterna()) {
        total += 150;
    }

    return total;
    }
    protected double aplicarUrgencia(double subtotal) {

    if (getUrgencia() == Urgencia.GARANTIA) {
        return 0.0;
    }

    if (getUrgencia() == Urgencia.PRIORITARIO) {
        return subtotal * 1.25;
    }

    return subtotal;
}
}

