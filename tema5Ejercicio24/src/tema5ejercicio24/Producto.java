/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio24;

/**
 *
 * @author alumno
 */
public class Producto {
    private String fechaCaducidad;//Creo los atributos generales de producto
    private int numeroLote;

    public Producto() {//Constructor sin parámetros
        fechaCaducidad="";
        numeroLote=0;
    }

    public Producto(String fechaCaducidad, int numeroLote) {//Constructor con parámetros
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }

    public String getFechaCaducidad() {//Creo los getters y setters
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    public void mostrarDatos() {//Metodo para mostrar los atributos
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Número de lote: " + numeroLote);
    }
}

