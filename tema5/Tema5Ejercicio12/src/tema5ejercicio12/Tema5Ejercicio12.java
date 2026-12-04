/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ejercicio12;

import java.util.Scanner;
import static tema5ejercicio12.Test.mostrarResultados;
public class Tema5Ejercicio12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce la longitud del cateto 1: ");//Pido la longitud de los catetos
        double c1 = teclado.nextDouble();

        System.out.print("Introduce la longitud del cateto 2: ");
        double c2 = teclado.nextDouble();

        Triangulo miTriangulo = new Triangulo(c1, c2);//Creo un triangulo y lo inicio con los valores de los catetos

        mostrarResultados(miTriangulo);//Llamo al método que muestra los datos de miTriangulo

    }
    
}
