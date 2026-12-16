
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class Maximo3 {

    static int maximo(int num1, int num2, int num3){
     int mayor, ab;
        if(num1>num2){
         ab=num1;
   
     }else {
          ab=num2;
     
     }
        if(ab>num3){
            mayor=ab;
        }else{
            mayor=num3;
        }
        return mayor;
    }
    //esta mal ordenado 
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca el primer numero:");
        int num1 = sc.nextInt();
        System.out.print("Introduzca el segundo numero:");
        int num2 = sc.nextInt();
        System.out.print("Introduzca el tercer numero:");
        int num3 = sc.nextInt();
        
       int mayor= maximo(num1, num2, num3);
        System.out.println("El numero mas alto es "+mayor);
    }
    
}
