/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

import java.time.LocalDate;

/**
 *
 * @author luisa
 */
public class Salida {
    
    private LocalDate fechaSalida;
    private Float horasalida;
    private Bus  myBus;
    private Ruta myRuta;
    private String estado;
    private int idsalida;
    private int asientosocupados=0;

    public Salida(LocalDate fechaSalida, Float horasalida, Bus myBus, Ruta myRuta,int idsalida) {
        this.horasalida = horasalida;
        this.fechaSalida = fechaSalida;
        this.myBus = myBus;
        this.myRuta = myRuta;
        this.estado = "PROGRAMADA";
        this.idsalida = idsalida;
    }
    public String toString(){
        return "IdSalida: "+idsalida+" Fecha Salida: "+fechaSalida+" Hora: "+horasalida+" Placa bus: "+myBus.getPlaca()+" TipoBus: "+myBus.getTipo()+" Capacidad: "+myBus.getCapacidad()+" Estado: "+this.estado;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public float getHorasalida() {
        return horasalida;
    }

    public Bus getMyBus() {
        return myBus;
    }

    public Ruta getMyRuta() {
        return myRuta;
    }

    public String getEstado() {
        return estado;
    }
    
    public String tipoBus(){
        return myBus.getTipo();
    }
    public String placaBus(){
        
        return myBus.getPlaca();
        
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public void setHorasalida(Float horasalida) {
        this.horasalida = horasalida;
    }

    public void setMyBus(Bus myBus) {
        this.myBus = myBus;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdsalida() {
        return idsalida;
    }
    
    
    public boolean verificarFecha(LocalDate fecha){
        if (this.fechaSalida.equals(fecha)||this.fechaSalida.equals(fecha.minusDays(1))||this.fechaSalida.equals(fecha.minusDays(2))) {
            this.myBus.setEstado("EN SERVICIO");
            return true;
        }
        this.myBus.setEstado("DISPONIBLE");
        return false;
    }
    
    public void saleSalida(){
    this.estado = "EN SERVICIO";
    }
    
    public void llegaSalida(){
    this.estado = "FINALIZADA";
    }
    public void cancelarSalida(){
    this.estado = "CANCELADA";
    }

    public int getAsientoLibre() {
        for (int i=0;i<this.myBus.getCapacidad();i++){
        if (this.myBus.getMyasientos(i).getEstado().equalsIgnoreCase("DISPONIBLE")){
                    return i;

        }
        }
        return Integer.MAX_VALUE;
    }
    
    public boolean ventaAsiento(){
        if (this.myBus.getTipo().equalsIgnoreCase("EJECUTIVO")) {
           if ((this.asientosocupados+1)>30) {
               return false;
        } 
        }
        else {if ((this.asientosocupados+1)>40) {
               return false;
                  }
        }
        this.asientosocupados=this.asientosocupados+1;
        return true;
    }
    
    public void salidasAct(LocalDate dia){
        if (!this.estado.equalsIgnoreCase("CANCELADA")) {
        if (this.fechaSalida.equals(dia)||this.fechaSalida.equals(dia.minusDays(1))||this.fechaSalida.equals(dia.minusDays(2))) {
            this.myBus.setEstado("EN SERVICIO");
            this.myBus.busLlego(myRuta);
            
        }
        else{ 
            if(this.fechaSalida.isBefore(dia)){
            llegaSalida();
            this.myBus.busVolvio(myRuta);
              }
        }
        }
    }
}