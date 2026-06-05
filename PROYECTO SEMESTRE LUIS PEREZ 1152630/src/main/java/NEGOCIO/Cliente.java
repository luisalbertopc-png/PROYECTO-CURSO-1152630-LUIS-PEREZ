/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

/**
 *
 * @author luis
 */
public class Cliente extends Persona{
    private String correo;
    public Cliente(String CEDULA, String NOMBRE,String Correo) {
        super(CEDULA, NOMBRE);
        this.correo=Correo;
    }
    
    public String toString(){
        return "CEDULA: "+getcedula()+" Nombre: "+getnombre();
    }

    public String getCorreo() {
        return correo;
    }
    
}
