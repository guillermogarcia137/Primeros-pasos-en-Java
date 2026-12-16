
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class EsPrimo {

    /**
     * @param args the command line arguments
     */
   
    static boolean esPrimo(int num){
    boolean primo;
    for(int i=2;i<num;i++){
        if((num%i)==0){
            primo=false;
            return primo;
        }
        
    }
      primo=true;
      return primo;
            
}
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
    
        int num;
        System.out.print("Introduzca un numero:");
        num = sc.nextInt();
    
        boolean primo=esPrimo(num);
        if (primo==true){
        System.out.println("El numero "+num+" es primo");
    
    }else if (primo==false){
        System.out.println("El numero "+num+" no es primo");
}
}
}