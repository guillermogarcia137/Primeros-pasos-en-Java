
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class SumaSobrecargada {

    /**
     * @param args the command line arguments
     */
     static void suma(int num1, int num2){
        
         num1+=num2;
         System.out.println("la suma de los dos numeros es "+num1);
    }
         static void suma(double num1, double num2){
        
         num1+=num2;
         System.out.println("la suma de los dos numeros es "+num1);
         
    }
   static void suma(double num1, double num2, double num3){
        
         num1+=num2;
         num1+=num3;
         System.out.println("la suma de los tres numeros es "+num1);
         
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double num1, num2, num3;
        
        System.out.print("Introduzca un numero:");
        num1 = sc.nextDouble();
        System.out.print("Introduzca un numero:");
        num2 = sc.nextDouble();
        System.out.print("Introduzca un numero:");
        num3 = sc.nextDouble();
        suma(3, 8);
        suma(4.6, 7.3);      
        suma(4, 5, 9);
    }
    
}

 