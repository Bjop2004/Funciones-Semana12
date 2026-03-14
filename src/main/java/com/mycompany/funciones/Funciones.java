/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.funciones;

/**
 *
 * @author User
 */
public class Funciones {
    //Declarar el metodo
    public static double calcularTotal(double precio, int cantidad){
        //Calcular el total
        double total = precio * cantidad;
        //Retornar el total
        return total;
    }
    public static void main(String[] args) {
        //Asignar valores
        double precio = 15;
        int cantidad = 5;
        //Usar el metodo 
        double resultado = calcularTotal (precio, cantidad);
        //Mostar el resultado 
        System.out.println("El valor total de su compra es: " + resultado);
       
    }
}
