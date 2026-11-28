/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author UPN
 */
public class CalculadoraGeometrica {

    public static double areaCuadrado(double lado) {
        return lado * lado;
    }

    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }

    public static void mostrarArea(String figura, double area) {
        System.out.printf("Area del %s: %.2f%n", figura, area);
    }

    public static void main(String[] args) {
        mostrarArea("cuadrado", areaCuadrado(5));
        mostrarArea("rectangulo", areaRectangulo(4, 6));
        mostrarArea("circulo", areaCirculo(3));
    }
}
