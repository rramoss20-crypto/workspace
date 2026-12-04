/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio24;

/**
 *
 * @author alumno
 */
public class ProductoCongelado extends Producto {
    private double tCongelacion;//Creo los atributos

    public ProductoCongelado() {//Constructor sin parámetros
        super();
        tCongelacion=0;
    }

    public ProductoCongelado(String fechaCaducidad, int numeroLote, double temperaturaCongelacion) {//Constructor con parámetros
        super(fechaCaducidad, numeroLote);
        this.tCongelacion = temperaturaCongelacion;
    }

    public double getTemperaturaCongelacion() {//Hago los getters y los setters
        return tCongelacion;
    }

    public void setTemperaturaCongelacion(double temperaturaCongelacion) {
        this.tCongelacion = temperaturaCongelacion;
    }

    @Override
    public void mostrarDatos() {//Metodo para mostrar llamando al metodo mostrar de la clase padre y complementandolo
        super.mostrarDatos();
        System.out.println("Temperatura de congelación recomendada: " + tCongelacion + " °C");
    }
}

