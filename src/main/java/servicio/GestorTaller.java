/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;
import java.util.ArrayList;
import java.util.List;
import modelo.EquipoReparacion;
/**
 *
 * @author Usuario
 */
public class GestorTaller {
    
    public List<EquipoReparacion> filtrarPorEstado(List<EquipoReparacion> ordenes, String filtro){
        List<EquipoReparacion> resultado = new ArrayList<>();
        for(EquipoReparacion e : ordenes){
            if("TODOS".equals(filtro) || e.getEstado().name().equals(filtro)){
                resultado.add(e);
            }
        }
        return resultado;
    }
}
