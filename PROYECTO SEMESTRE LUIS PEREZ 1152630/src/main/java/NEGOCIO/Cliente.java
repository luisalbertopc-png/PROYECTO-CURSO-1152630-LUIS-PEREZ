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
    
    public Cliente(String CEDULA, String NOMBRE) {
        super(CEDULA, NOMBRE);
    }
    
    public String toString(){
        return "CEDULA: "+getcedula()+" Nombre: "+getnombre();
    }
}
