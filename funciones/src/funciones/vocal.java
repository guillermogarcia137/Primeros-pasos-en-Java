
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class vocal {

    /**
     * @param args the command line arguments
     */
    static boolean letra(int a){
        boolean vocal;
        if(a=='a'|a=='A'||a=='e'||a=='E'||a=='i'||a=='I'||a=='o'||a=='O'||a=='u'||a=='U'){
            vocal=true;
        }else{
            vocal=false;
        }
        return vocal;
    }
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca una letra:");
        int a = sc.nextInt();    
        letra(a);
        System.out.print("hola");
    }
}
    


