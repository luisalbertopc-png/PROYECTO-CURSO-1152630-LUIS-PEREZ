/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

/**
 *
 * @author luis
 */
public class Usuario extends Persona{
private String usuario;
private String clave;
    
    public Usuario(String CEDULA, String NOMBRE,String clave,String usuario) {
        super(CEDULA, NOMBRE);
        this.clave=clave;
        this.usuario=usuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getClave() {
        return clave;
    }
    
}
