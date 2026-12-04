/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio12;

/**
 *
 * @author alumno
 */
public class Triangulo {
    private double cateto1;//Creo los atributos del triangulo
    private double cateto2;

    public Triangulo(double cateto1, double cateto2) {//Construcctor por parámetros
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
    }

    public double getCateto1() {//Creo los getters y los setters
        return cateto1;
    }

    public void setCateto1(double cateto1) {
        this.cateto1 = cateto1;
    }

    public double getCateto2() {
        return cateto2;
    }

    public void setCateto2(double cateto2) {
        this.cateto2 = cateto2;
    }
}

