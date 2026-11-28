/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab07;

/**
 *
 * @author UPN
 */
public class Lab07 
{public static double calc(int t, double a, double b) {
       if (t == 1) {
            double r = a * a;
            System.out.println("Resultado: " + r);
            return r;
        } else if (t == 2) {
            double r = a * b;
            System.out.println("Resultado: " + r);
            return r;
        } else if (t == 3) {
            double r = 3.1416 * a * a;
            System.out.println("Resultado: " + r);
            return r;
        } else {
            System.out.println("Error");
            return 0;
        }
    }
}

