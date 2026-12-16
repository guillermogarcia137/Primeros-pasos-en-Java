
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class NumerosAmigos {

    /**
     * @param args the command line arguments
     */
    
    static boolean numerosAmigos(int num1, int num2){
        int n=1, suma1=0, suma2=0;
        boolean amigo;
        while(n<num1){
            if((num1%n)==0){
                suma1+=n;
                
            }
            n++;
        }
        n=1;
          while(n<num2){
            if((num2%n)==0){
                suma2+=n;
                
            }
            n++;
        }
        if(suma1==num2&&suma2==num1){
          amigo=true;
        return amigo;
        }
        amigo=false;
           return amigo;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int num1, num2;
        
        System.out.print("Introduzca un numero:");
        num1 = sc.nextInt();
        System.out.print("Introduzca un numero:");
        num2 = sc.nextInt();
 
        boolean amigo=numerosAmigos(num1,num2);
        
        if (amigo==true){
            
            System.out.println("Los numeros "+num1+" y "+num2+(" son numeros amigos"));
        }else if (amigo==false){
            System.out.println("Los numeros "+num1+" y "+num2+(" no son numeros amigos"));

        }
    
    }
    
}
