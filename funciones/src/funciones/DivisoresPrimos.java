
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class DivisoresPrimos {

    /**
     * @param args the command line arguments
     */
    static int esPrimo(int num){
    int n=0;
      
         for(int i=2;i<=num;i++){
           i=2;
             if((num%i)==0){
            
          }
            
        num=(num/i);
        n++;
     }
      return n;
            
}
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
    
        int num;
        System.out.print("Introduzca un numero:");
        num = sc.nextInt();
    
        int n=esPrimo(num);
        
        System.out.println("El numero "+num+" tiene "+n+" divisores primos");
}
}
