/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio24;

/**
 *
 * @author alumno
 */
public class Test {
    
    public static void main(String[] args) {
        ProductoFresco fresco = new ProductoFresco("15/12/2026", 101, "01/12/2026", "España");//Genero un producto de cada tipo
        ProductoRefrigerado refrigerado = new ProductoRefrigerado("20/01/2027", 202, "ORG-8842");
        ProductoCongelado congelado = new ProductoCongelado("10/08/2027", 303, -18.5);

        System.out.println(" PRODUCTO FRESCO ");//Muestro los atributos de cada uno de los productos
        fresco.mostrarDatos();

        System.out.println("\n PRODUCTO REFRIGERADO ");
        refrigerado.mostrarDatos();

        System.out.println("\n PRODUCTO CONGELADO ");
        congelado.mostrarDatos();
    }
}


