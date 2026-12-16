
package clases;

public class Persona {
    String nombre = "Default";
    int edad = 18;
    double estatura;
    
    //Creamos una funcion, no se puede poner el static 
    public void cumplirAños(){
    edad++;
    }
    
    
    //----------------------------------
    //definicion, constructor es un metodo, que tiene el nombre de la clase y permite generar los objetos de esa clase 
    //es el constructor, tiene que llamarse igual que la clase
    //me permite generar objetos de esa clase 
  
    public Persona(String nombre, int e){
        this.nombre = nombre;
        this.edad = e;
        
    }
    public Persona(String nombre){
        this.nombre = nombre;
    }
    public Persona(){
        this.nombre = nombre;
    }
    //Al tener dos
    //Esto se llama sobrecarga de constructores y te permite crear objetos de distintas maneras.
    // esto lo voy a hacer para que no me de error para que puedas meter, nombre, nombre y edad o nada
    
    //------------------------------------
    
}
