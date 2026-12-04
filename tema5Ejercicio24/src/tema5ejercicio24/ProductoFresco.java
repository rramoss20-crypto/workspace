/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio24;

/**
 *
 * @author alumno
 */
public class ProductoFresco extends Producto {
    private String fechaEnvasado;
    private String paisOrigen;//Creo los atributos

    public ProductoFresco() {//Constructor sin parámetros
        super();
        fechaEnvasado="";
        paisOrigen="";
    }

    public ProductoFresco(String fechaCaducidad, int numeroLote, String fechaEnvasado, String paisOrigen) {//Constructor con parámetros
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    public String getFechaEnvasado() {//Hago los getters y los setters
        return fechaEnvasado;
    }

    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    @Override
    public void mostrarDatos() {//Metodo para mostrar llamando al metodo mostrar de la clase padre y complementandolo
        super.mostrarDatos();
        System.out.println("Fecha de envasado: " + fechaEnvasado);
        System.out.println("País de origen: " + paisOrigen);
    }
}

