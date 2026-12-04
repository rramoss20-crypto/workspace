/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio12;

/**
 *
 * @author alumno
 */

public class Test {

    
    public static double calcularHipotenusa(Triangulo t) {//Método para calcular la hiopotenusa
        double c1 = t.getCateto1();
        double c2 = t.getCateto2();
        return Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
    }

    public static void mostrarResultados(Triangulo t) {//Método para mostrar los datos del triangulo
        double hipotenusa = calcularHipotenusa(t);
        System.out.println(" RESULTADOS ");
        System.out.println("Cateto 1: " + t.getCateto1());
        System.out.println("Cateto 2: " + t.getCateto2());
        System.out.printf("Hipotenusa: "+ hipotenusa );
    }
}

