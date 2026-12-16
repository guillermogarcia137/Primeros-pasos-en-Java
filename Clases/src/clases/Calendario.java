
package clases;
public class Calendario {
    int año = 2026, mes = 2, dia=1;
    
    
    //Constructor
    Calendario(int año, int mes, int dia){
        this.año = año;
        this.mes = mes;
        this.dia = dia;
    }
    //metodos
    public void mostrar(){
        System.out.println("Hoy es: " +dia+"/"+mes+"/"+año);
    }
    void incrementarMes(){
        mes++;
        if (mes >=13){
            año++;
            mes = 1;
        }
    }
    void incrementarDia(){
        switch (mes){
            case 1,3,5,7,8,10,12->{
                if (dia ==31){
                    dia = 1;
                    incrementarMes();
                }else{
                    dia++;
                }
            }
            case 4,6,9,11->{
                if (dia ==30){
                    dia = 1;
                    incrementarMes();
                }else{
                    dia++;
                }
            }
            case 2->{
                if (dia ==28){
                    dia = 1;
                    incrementarMes();
                }else{
                    dia++;
                }
            }
        }
            
        
    }
    void incrementarAño(int incremento){
        if (incremento >0){
            año += incremento;

        }
    }
    
    //--------------------------------------------------------
    
    //set y get 
    public void setAño(int año){
        if(año>0){
            this.año=año;
        }else{
            System.out.println("");
        }
    }
    public int getAño(){
        return año;
    }
    public void setMes(int mes){
        if (mes>0 &&mes<=12){
            this.mes = mes;
        }else{
            System.out.println("Numero erroneo");
        }
    }
    public int getMes(){
        return mes;
    }
    public void setDia(int dia){
        switch (mes){
            case 1,3,5,7,8,10,12->{
                if(dia>0 && dia<32){
                    this.dia=dia;
                }else{
                    System.out.println("Dia erroneo en mes" + mes);
                }
            }
            case 4,6,9,11->{
                if (dia>0 && dia<31){
                    this.dia=dia;
                }else{
                    System.out.println("Dia erroneo en mes" + mes);
                }
            }
            case 2->{
                if (dia>0 && dia<29){
                    this.dia=dia;
                }else{
                    System.out.println("Dia erroneo en mes" + mes);
                }
            }
        }
    }
    public int getDia(){
        return dia;
    }
    boolean iguales(Calendario otroCalendario){
        boolean iguales = false;
        
        if (dia == otroCalendario.dia && mes==otroCalendario.mes && año==otroCalendario.año){
            iguales=true;
        }
        return iguales;
    }
    
    
    
}
