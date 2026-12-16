

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class Calculadora {

    /**
     * @param args the command line arguments
     */
   
    static double calculadora(double num1, double num2, int operacion){
        
        double total=0;
        switch(operacion){
            case 1 -> {
                total=(num1+num2);
                return total;
                
            }
            
            case 2 -> {
                total=(num1-num2);
                return total;
            }
                    
            case 3 -> {
                total=(num1*num2);
                return total;
            }
                    
            case 4 -> {
                total=(num1/num2);
                return total;
            }
        }
        
        return total;
    }

    
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double num1, num2;
        int operacion;
        System.out.print("Introduzca un numero:");
        num1 = sc.nextDouble();
        System.out.print("Introduzca un numero:");
        num2 = sc.nextDouble();
       
        System.out.println("=====CALCULADORA=====");

        System.out.println("1.Sumar");
        System.out.println("2.Restar");
        System.out.println("3.Multiplicar");
        System.out.println("4.Dividir");
        System.out.println("==============================");
        operacion = sc.nextInt();

        
        double total=calculadora(num1, num2, operacion);
        
         System.out.println("El resultado de la operacion  es:"+total);
    }
    
}
