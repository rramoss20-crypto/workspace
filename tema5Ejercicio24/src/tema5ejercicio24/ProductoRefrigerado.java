/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio24;

/**
 *
 * @author alumno
 */
public class ProductoRefrigerado extends Producto {
    private String codigoOrganismo;//Creo los atributos

    public ProductoRefrigerado() {//Constructor sin parámetros
        super();
        codigoOrganismo="";
    }

    public ProductoRefrigerado(String fechaCaducidad, int numeroLote, String codigoOrganismo) {//Constructor con parámetros
        super(fechaCaducidad, numeroLote);
        this.codigoOrganismo = codigoOrganismo;
    }

    public String getCodigoOrganismo() {//Hago los getters y los setters
        return codigoOrganismo;
    }

    public void setCodigoOrganismo(String codigoOrganismo) {
        this.codigoOrganismo = codigoOrganismo;
    }

    @Override
    public void mostrarDatos() {//Metodo para mostrar llamando al metodo mostrar de la clase padre y complementandolo
        super.mostrarDatos();
        System.out.println("Código del organismo de supervisión alimentaria: " + codigoOrganismo);
    }
}

