package clases;
import java.util.*;
public class Clases {
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        cambio();
        
    }//cierre main
    
    //--------------------------------------
    //ejercicio MarcaPaginas
    //--------------------------------------
    static void lecturas() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cual es el titulo del libro?");
        MarcaPagina libro1 = new MarcaPagina();
        libro1.titulo = sc.nextLine();

        System.out.println("Cuantas paginas tiene?");
        libro1.totalPaginas = sc.nextInt();
        sc.nextLine();

        while (true) {
            System.out.println("Que quieres hacer?");
            menuLecturas();
            String opcion = sc.nextLine().toLowerCase();

            switch (opcion) {
                case "leer" -> {
                    libro1.incrementarPagina();
                    System.out.println("Ahora vas por la pagina " + libro1.mostrarPagina());
                }
                case "mostrar pagina", "mostrar" -> {
                    System.out.println("Pagina actual: " + libro1.mostrarPagina());
                }
                case "volver a empezar", "volver" -> {
                    libro1.reiniciar();
                    System.out.println("Volvemos a empezar");
                }
                case "salir" -> {
                    return;
                }
                default -> {
                    System.out.println("ERROR, selecciona una opcion");
                }
            }
        }
    }

    //enumerados
    enum DiasDeLaSemana {LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO}
    
    
    
    static void menuLecturas(){
        System.out.println("Leer");
        System.out.println("Mostrar pagina");
        System.out.println("Volver a empezar");
        System.out.println("Salir");
    }
    
    
    //--------------------------------------
    //ejercicio calendario
    //--------------------------------------
    static void calendario(){
        Calendario c1= new Calendario(2026,3,20);
        System.out.println("Hoy es: " +c1.getDia()+"/"+c1.getMes()+"/"+c1.getAño());
        c1.incrementarDia();
        c1.mostrar();
        Calendario c2 = new Calendario(2026,3,20);
        System.out.println("Iguales ? " +c2.iguales(c1));
    }
    //--------------------------------------
    //ejercicio cambio
    //--------------------------------------
    
    public static void cambio() {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Que quieres comprar?");
        String compra = sc.nextLine();

        String[] productos = compra.split(",");
        double precio = compra.length() * 0.5; // El precio huees de 0,50€ por cada caracter introducido.

        System.out.println("El precio es de " + precio + "€");
        System.out.println("¿Cuanto me das?");

        double dinero = sc.nextDouble();

        Cambio cl = new Cambio(precio, dinero);
        cl.mostrarCambio();
    }

    
    
    
    
    //--------------------------------------
    //Ejercicio cuenta corriente
    //--------------------------------------
    public static void cuenta() {
    Scanner sc = new Scanner(System.in);
    CuentaCorriente cc1 = new CuentaCorriente("0123A", "Batman");

    int opcion, cantidad;

    do {
        System.out.println("1. Meter dinero");
        System.out.println("2. Sacar dinero");
        System.out.println("3. Mostrar informacion");
        System.out.println("0. Salir");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Cuanto quieres meter? ");
                cantidad = sc.nextInt();
                cc1.meterDinero(cantidad);
                break;

            case 2:
                System.out.print("Cuantos quieres retirar?");
                cantidad = sc.nextInt();
                cc1.sacarDinero(cantidad);
                break;

            case 3:
                cc1.mostrarInformacion();
                break;

            case 0:
                sc.close();
                break;
                

            default:
                System.out.println("Opcion incorrecta");
        }

    } while (opcion != 0);
}
    
    
    
    
    
    //--------------------------------------
    //Ejercicio Estudiantes 
    //--------------------------------------
    public static void pruebasEstudiantes(){
        Estudiante Robin = new Estudiante();
        
    }
    
    
    
    //--------------------------------------
    //Ejercicio ejemploPersona
    //--------------------------------------
    public static void ejemploPersona(){
        Persona p1 = new Persona("Pepe");
        //p1.nombre = "Pepe";
        //1.edad = 35;
        System.out.println(p1.nombre + " tiene " +  p1.edad + " años");
        p1.cumplirAños();
        System.out.println(p1.edad + " años");
    }
    public static void ejemploScanner(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dime tu nombre");
        //p3.nombre = sc.next();
        Persona p3 = new Persona(sc.next());
        System.out.println("Tu nombre es " + p3.nombre);
    }
}
