/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioresuelto5;

public class Calculos {
    static double Calcular_suma(double suma, double x) {
    double resultado_suma = suma + x;
    return resultado_suma;
    }
    
    static double Calcular_x(double x, double y) {
    double resultado_x = x + Math.pow(y, 2);
    return resultado_x;
    }
    
    static double Calcular_suma2(double resultado_suma, double resultado_x, double y) {
    double resultado_suma2 = resultado_suma + (resultado_x / y);
    return resultado_suma2;
    }
}
