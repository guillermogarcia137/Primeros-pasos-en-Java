
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class Calculadora2 {

    /**
     * @param args the command line arguments
     */
   static double calculadora(double num1, double num2, int operacion){
      double total = 0;
       if(operacion==1){
            total=suma(num1, num2);
            
        }else if(operacion==2){
            total=resta(num1, num2);
            
        }else if(operacion==3){
            total=multiplicar(num1, num2);
            
        }else if(operacion==4){
            total=dividir(num1, num2);
            
}       else if(operacion==5){
            System.out.println("FIN DEL PROGRAMA");
         }
    return total;

   }
    static double suma(double num1, double num2){
       return (num1+num2);
       
    }
    
    static double resta(double num1, double num2){
        return (num1-num2);
     
    }
    
    static double multiplicar(double num1, double num2){
        return (num1*num2);
      
    }
    
    static double dividir(double num1, double num2){
        return (num1/num2);
        
    }
        
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double num1, num2, total;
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
        System.out.println("5.Salir del programa");
        System.out.println("==============================");
        operacion = sc.nextInt();

        
        total=calculadora(num1, num2, operacion);
        
        System.out.println("El resultado de la operacion es:"+total);
         
    }
    
}
