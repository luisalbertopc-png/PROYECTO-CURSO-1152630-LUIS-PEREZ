/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

/**
 *
 * @author luisa
 */
public class Tiquete {
private Salida mySalida;
private Asiento myAsiento;
private String estado;
private Float precio;
private Cliente myCliente;
private int idtiquete;

    public Tiquete(Salida salida, Asiento asiento, int idtiquete, Cliente myCliente) {
        this.mySalida = salida;
        this.myAsiento = asiento;
        this.idtiquete = idtiquete;
        this.estado = "VIGENTE";
        this.myCliente = myCliente;
        this.precio= salida.getMyRuta().getTarifaBase();
        if (salida.getMyBus().getTipo().equalsIgnoreCase("EJECUTIVO")) {
            this.precio=this.precio*1.2f;
        }
    }

    public Salida getSalida() {
        return mySalida;
    }

    public Asiento getAsiento() {
        return myAsiento;
    }

    public void setSalida(Salida salida) {
        this.mySalida = salida;
    }

    public void setAsiento(Asiento asiento) {
        this.myAsiento = asiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String cancelarTiquete(){
        if (this.estado.equalsIgnoreCase("CANCELADO")) {
            return "Tiquete no se puede cancelar dos veces";
        }
        this.estado="CANCELADO";
        return "Tiquete cancelado correctamente";
    }
    
    public boolean tiqueteActivo(){
        if (this.getEstado().equalsIgnoreCase("CANCELADO")) {
        return false;
        }
    return true;
    }

    public Float getPrecio() {
        return precio;
    }

    public Cliente getMyCliente() {
        return myCliente;
    }

    public int getIdtiquete() {
        return idtiquete;
    }

    public void setPrecio(Float precio) {
        this.precio = precio;
    }

    public void setMyCliente(Cliente myCliente) {
        this.myCliente = myCliente;
    }

    public void setIdtiquete(int idtiquete) {
        this.idtiquete = idtiquete;
    }
    
    public String toString(){
        return "Tiquete: TQ"+this.idtiquete+
                "\n Pasajero: "+this.myCliente.getcedula()+"-"+this.myCliente.getnombre()+
                "\n Salida: "+this.mySalida.getIdsalida()+
                "\n Origen: "+this.mySalida.getMyRuta().getorigen()+" Destino: "+this.mySalida.getMyRuta().getdestino()+
                "\n Silla: "+this.myAsiento.getNumero()+
                "\n Fecha: "+this.mySalida.getFechaSalida()+
                "\n Precio: "+this.precio;
    }
    
    public String reporte(){
        return "Tiquete: TQ"+this.idtiquete+
                " Pasajero: "+this.myCliente.getcedula()+"-"+this.myCliente.getnombre()+
                " Silla: "+this.myAsiento.getNumero();
                }
}
