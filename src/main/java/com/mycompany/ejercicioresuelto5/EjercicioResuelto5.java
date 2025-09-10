/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioresuelto5;
import java.util.Scanner;

public class EjercicioResuelto5 {

    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        double suma, x, y;
        
        System.out.println("Ingrese el valor de la suma: ");
        suma = Leer.nextDouble();
        
        System.out.println("Ingrese el valor de la x: ");
        x = Leer.nextDouble();
        
        System.out.println("Ingrese el valor de la y: ");
        y = Leer.nextDouble();
        
        double resultado_suma = Calculos.Calcular_suma(suma, x);
        double resultado_x = Calculos.Calcular_x(x, y);
        double resultado_suma2 = Calculos.Calcular_suma2(resultado_suma, resultado_x, y);
        
        System.out.println("El valor de la suma es: " + resultado_suma2);
                
    }
}
