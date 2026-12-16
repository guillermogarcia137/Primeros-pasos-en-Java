
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class parees {

    /**
     * @param args the command line arguments
     */
   
    static void pares(int num){
       int i;
        for(i=1;i<num;i++){
        
        int resto=(i%2);
        
        if(resto==0){
            System.out.println(i);
        }
            
        }
        
    }
            
            
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Introduzca un numero:");
        num = sc.nextInt();
    
        pares(num);
    }
    
}
