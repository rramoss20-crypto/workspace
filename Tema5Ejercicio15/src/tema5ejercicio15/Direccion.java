/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio15;

/**
 *
 * @author alumno
 */
public class Direccion {
    private String piso;
    private String ciudad;
    private String calle;
    private int numero;
    
    public void setPiso(String p){
        piso=p;
    }
    public void setCiudad(String c){
        ciudad=c;
    }
    public void setCalle(String ca){
        calle=ca;
    }
    public void setNumero(int n){
        numero=n;
    }
    
    public String getPiso() {
        return piso;
    }
    public String getCalle() {
        return calle;
    }
    public String getCiudad() {
        return ciudad;
    }
    public int getNumero() {
        return numero;
    }
    
    
}
