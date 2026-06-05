/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;
/**
 *
 * @author luisa
 */
public class Bus implements Comparable<Bus>{
private String placa;
private Asiento[] myAsientos;
private String tipo;
private String estado;
private String localizacion;


    public Bus(String tipo,String placa,String localizacion) {
        this.tipo = tipo;
        this.placa = placa;
            if (this.tipo.equalsIgnoreCase("EJECUTIVO")){
                this.myAsientos=new Asiento[30];
            for (int i=0;i<30;i++){
            myAsientos[i]=new Asiento(i+1);
            }}
            else {this.myAsientos=new Asiento[40];
            for (int i=0;i<40;i++){
            myAsientos[i]=new Asiento(i+1);
            }}
            this.estado = "DISPONIBLE";
            this.localizacion=localizacion;
            
    } 

    public Asiento getMyasientos(int N) {
        return myAsientos[N];
        }

    public String getTipo() {
        return tipo;
    }
    
    public String getPlaca() {
        return placa;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }
    
    public int getCapacidad(){
            if (this.tipo.equalsIgnoreCase("EJECUTIVO")){
                return 30;}
            return 40;
    }
    
    public String toString(){
        return "Placa: "+this.placa+" Tipo: "+this.tipo+"  Capacidad: "+this.getCapacidad()+" Estado: "+this.estado;
    }
    
        @Override
    public int compareTo(Bus b) {
        return this.placa.compareTo(b.placa);
    }
    
    public void busLlego(Ruta myRuta){
    localizacion=myRuta.getdestino();
    }
    
    public void busVolvio(Ruta myRuta){
    localizacion=myRuta.getorigen();
    }
              
}



