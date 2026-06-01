/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

/**
 *
 * @author luisa
 */
public class Asiento {
private int numero;
private String estado;

    public Asiento(int Numero) {
        this.numero = Numero;
        this.estado = "DISPONIBLE";
    }

    public int getNumero() {
        return numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String DISPONIBLE) {
        this.estado = DISPONIBLE;
    }

}
