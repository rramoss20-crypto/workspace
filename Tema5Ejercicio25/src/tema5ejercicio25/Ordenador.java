/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author LENOVO
 */
public class Ordenador {
    private int memoriaRAM;
    private int capacidadDiscoDuro;
    private String modeloProcesador;
    private String modeloTarjetaGrafica;
    private double precio;

    public Ordenador() {
        this.memoriaRAM = 0;
        this.capacidadDiscoDuro = 0;
        this.modeloProcesador = "";
        this.modeloTarjetaGrafica = "";
        this.precio = 0.0;
    }

    public Ordenador(int memoriaRAM, int capacidadDiscoDuro, String modeloProcesador, String modeloTarjetaGrafica, double precio) {
        this.memoriaRAM = memoriaRAM;
        this.capacidadDiscoDuro = capacidadDiscoDuro;
        this.modeloProcesador = modeloProcesador;
        this.modeloTarjetaGrafica = modeloTarjetaGrafica;
        this.precio = precio;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public int getCapacidadDiscoDuro() {
        return capacidadDiscoDuro;
    }

    public void setCapacidadDiscoDuro(int capacidadDiscoDuro) {
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }

    public String getModeloProcesador() {
        return modeloProcesador;
    }

    public void setModeloProcesador(String modeloProcesador) {
        this.modeloProcesador = modeloProcesador;
    }

    public String getModeloTarjetaGrafica() {
        return modeloTarjetaGrafica;
    }

    public void setModeloTarjetaGrafica(String modeloTarjetaGrafica) {
        this.modeloTarjetaGrafica = modeloTarjetaGrafica;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void mostrarDatos() {
        System.out.print("RAM: " + memoriaRAM + " GB | Disco Duro: " + capacidadDiscoDuro + " GB | Procesador: " + modeloProcesador +
                         " | Gráfica: " + modeloTarjetaGrafica + " | Precio: " + precio + " €");
    }
}

