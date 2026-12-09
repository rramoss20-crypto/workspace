/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author LENOVO
 */
public class Servidor extends Ordenador {
    private double tamanoMonitor;
    private String modeloTeclado;
    private String modeloRaton;

    public Servidor() {
        super();
        this.tamanoMonitor = 0.0;
        this.modeloTeclado = "";
        this.modeloRaton = "";
    }

    public Servidor(int memoriaRAM, int capacidadDiscoDuro, String modeloProcesador, String modeloTarjetaGrafica, double precio,
                    double tamanoMonitor, String modeloTeclado, String modeloRaton) {
        super(memoriaRAM, capacidadDiscoDuro, modeloProcesador, modeloTarjetaGrafica, precio);
        this.tamanoMonitor = tamanoMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }

    public double getTamanoMonitor() {
        return tamanoMonitor;
    }

    public void setTamanoMonitor(double tamanoMonitor) {
        this.tamanoMonitor = tamanoMonitor;
    }

    public String getModeloTeclado() {
        return modeloTeclado;
    }

    public void setModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }

    public String getModeloRaton() {
        return modeloRaton;
    }

    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }

    public void mostrarDatos() {
        System.out.print("[SERVIDOR] ");
        super.mostrarDatos();
        System.out.println(" | Monitor: " + tamanoMonitor + "\" | Teclado: " + modeloTeclado + " | Ratón: " + modeloRaton);
    }
}

