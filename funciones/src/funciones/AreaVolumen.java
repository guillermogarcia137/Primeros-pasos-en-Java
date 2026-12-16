
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class AreaVolumen {

    /**
     * @param args the command line arguments
     */
    static void operacion(double radio, double altura, int calculo){
        switch(calculo){
            
            case 1:         
        }
        
    }
    
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double radio, altura;
        System.out.print("Introduzca el radio:");
         radio= sc.nextInt();
        System.out.print("Introduzca el altura:");
         altura= sc.nextInt();
         System.out.print("Que quieres calcular?: area (1) volumen (2)");
         int calculo=sc.nextInt();
         operacion(radio, altura, calculo);
    }
    
}

