import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class AreaVolumenLongitud {

    /**
     * @param args the command line arguments
     */
    static double calculadora(double radio, int operacion){
        double total=0, h;
        Scanner sc = new Scanner(System.in);

        switch(operacion){
            case 1 -> {
                total=(2*radio*Math.PI);
                return total;
                
            }
            
            case 2 -> {
                total=(radio*radio*Math.PI );
                return total;
            }
                    
            case 3 -> {
                total=(4*Math.PI *radio*radio);
                return total;
            }
                    
            case 4 -> {
                
                System.out.print("Introduzca la altura del cilindro:");
                h = sc.nextDouble();
              
                total=(2*Math.PI*radio*(radio+h));
                return total;
            }
            case 5 -> {
                total=((4/3)*Math.PI *radio*radio*radio);
                return total;
            }
            case 6 -> {
             
                System.out.print("Introduzca la altura del cilindro:");
                h = sc.nextDouble();
                
                total=(Math.PI *radio*radio*h);
                return total;
            }
 
            
            case 8 -> {
            System.out.print("FIN DEL PROGRAMA");
             
            }
        }
        
        return total;
    }

    
    
    public static void main(String[] args) {
        // TODO code application logic here
        int operacion=0;
        while(operacion!=8){
        Scanner sc = new Scanner(System.in);
        double radio;
        
        do{
        System.out.print("Introduzca el radio en cm:");
        radio = sc.nextDouble();
       
        System.out.println("===== MENU DE OPERACIONES=====");

        System.out.println("1.Longitud de la circunferencia ");
        System.out.println("2.Area del circulo");
        System.out.println("3.Area de la esfera");
        System.out.println("4.Area del cilindro");
        System.out.println("5.Volumen de la esfera");
        System.out.println("6.Volumen del cilindro");       
        System.out.println("7.Nuevo radio");
        System.out.println("8.Salir del programa");
        System.out.println("==============================");
        
        System.out.print("Que operacion quiere realizar?:");
        operacion = sc.nextInt();
        
        
       
        
      
        }while(operacion==7);
            
        double total=calculadora(radio, operacion);
        
        System.out.println("El resultado de la operacion es:"+total+"cm");
         
    }
    
}
}