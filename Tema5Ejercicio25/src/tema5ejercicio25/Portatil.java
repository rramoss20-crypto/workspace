/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author LENOVO
 */
public class Portatil extends Ordenador {
    private String marca;
    private double tamanoPantalla;
    private double peso;

    public Portatil() {
        super();
        this.marca = "";
        this.tamanoPantalla = 0.0;
        this.peso = 0.0;
    }

    public Portatil(int memoriaRAM, int capacidadDiscoDuro, String modeloProcesador, String modeloTarjetaGrafica, double precio,
                    String marca, double tamanoPantalla, double peso) {
        super(memoriaRAM, capacidadDiscoDuro, modeloProcesador, modeloTarjetaGrafica, precio);
        this.marca = marca;
        this.tamanoPantalla = tamanoPantalla;
        this.peso = peso;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(double tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void mostrarDatos() {
        System.out.print("[PORTÁTIL] ");
        super.mostrarDatos();
        System.out.println(" | Marca: " + marca + " | Pantalla: " + tamanoPantalla + "\" | Peso: " + peso + " kg");
    }
}

