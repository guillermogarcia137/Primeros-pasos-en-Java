package clases;
public class Estudiante {
    String dni;
    String nombre;
    String fechaNacimiento;
    String direccion;
    String ciclo;
    int numeroModulos;
    int notas[];
    
    
    //Constructores
    Estudiante(){
        
    }
    Estudiante(String nombre){
        this.nombre = nombre;
    }
    Estudiante(String dni, String nombre){
        this.dni = dni;
        this.nombre = nombre;
        
    }
    
    
    
}

