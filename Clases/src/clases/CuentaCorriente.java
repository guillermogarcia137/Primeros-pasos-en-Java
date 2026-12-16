package clases;

public class CuentaCorriente {
    String dni, nombre;
    double saldo;
    
    //Costructor
    
    CuentaCorriente(String dni, String nombre){
        this.dni = dni;
        this.nombre = nombre;
        double saldo = 0;
        
        
        //System.out.println("Saldo: " + saldo +"€");
    }
    //metodos
    public void sacarDinero(int cantidad){
       if (cantidad <= saldo){
           System.out.println("Imprimiendo...");
           saldo -= cantidad;
           mostrarInformacion();
       }else {
           System.out.println("ERROR");
           System.out.println("Saldo insuficiente");
           mostrarInformacion();
       }
    }
    public void meterDinero(int cantidad){
        saldo += cantidad;
        mostrarInformacion();

    }
    public void mostrarInformacion (){
        System.out.println("Saldo actual: " + saldo);
    }
}
