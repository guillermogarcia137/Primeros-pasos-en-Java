
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class Horas {

    /**
     * @param args the command line arguments
     */
    
    static int diferencia(int hora1, int minuto1, int hora2, int minuto2){
       int minutosTotales;
        if(hora1<hora2){
  
           
            hora2-=hora1;
            minutosTotales=(hora2*60)+minuto2-minuto1;
            return minutosTotales;

        }
  
           
            hora1-=hora2;
            minutosTotales=(hora1*60)+minuto1-minuto2;
            return minutosTotales;
        }
        
    
            
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int hora1, minuto1, hora2, minuto2;
        System.out.print("Introduzca la primera hora:");
        hora1 = sc.nextInt();
        System.out.print("Introduzca los minutos de la primera hora:");
        minuto1 = sc.nextInt();
        System.out.print("Introduzca la segunda hora:");
        hora2 = sc.nextInt();
        System.out.print("Introduzca los minutos de la segunda hora:");
        minuto2 = sc.nextInt();
     
       int minutosTotales=diferencia(hora1, minuto1, hora2, minuto2);
       
        System.out.println("La diferencia de tiempo es de "+minutosTotales+" minutos");
       
        
    }
}
