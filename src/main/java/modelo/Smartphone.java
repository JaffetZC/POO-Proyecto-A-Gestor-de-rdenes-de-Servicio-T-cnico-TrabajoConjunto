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

    public Smartphone(String codigoOrden, String nombreCliente, String fallaReportada, String estado, String urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, String sistemaOperativo, boolean cambioPantalla) {
        super(codigoOrden, nombreCliente, fallaReportada, estado, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        this.sistemaOperativo = sistemaOperativo;
        this.cambioPantalla = cambioPantalla;
    }

    @Override
    public double calcularPresupuesto() {
      int precio = 0;
      for(int i = 0; i<=horasManoObra;i++ ){
          precio = precio + 250;
        }
      if(cambioPantalla){
          precio = precio+1800;
      }
        System.out.print("El total a pagar es de: ");
        return precio;
    }

    @Override
    public String getEspecificacionTecnica() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
