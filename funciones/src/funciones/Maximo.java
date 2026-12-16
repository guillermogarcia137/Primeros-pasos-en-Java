
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class Maximo {

    /**
     * @param args the command line arguments
     */
    static int maximo(int num1, int num2){
     int mayor;
        if(num1>num2){
         mayor=num1;
   
     }else {
          mayor=num2;
     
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
        maximo(num1, num2);
    }
    
}
