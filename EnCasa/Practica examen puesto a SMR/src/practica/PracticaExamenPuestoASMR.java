package practica;
import java.util.*;
public class PracticaExamenPuestoASMR {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.forLanguageTag("es-ES")); //para que podamos poner 1,8 por ejemplo en el Scanner
        
        String tNombre[] = new String[0];
        int tEdad[] = new int[0];
        double tAltura[] = new double[0];
        System.out.println("Dame los datos de 3 personas");
        for (int i = 0; i < 3; i++) {
            System.out.println("Dime su nombre ");
            String nombre = sc.next();
            System.out.println("Dime su edad ");
            int edad = sc.nextInt();
            System.out.println("Dime su altura ");
            double altura = sc.nextDouble();
            System.out.println("Siguiente");
            tNombre = insertar(tNombre, nombre);
            tEdad = insertar(tEdad, edad);
            tAltura = insertar(tAltura, altura);
        }//cierre for
        System.out.println("Tabla nombre: "+ Arrays.toString(tNombre));
        System.out.println("Tabla edad "+ Arrays.toString(tEdad));
        System.out.println("Tabla altura "+Arrays.toString(tAltura));
        
        System.out.println("Tabla nombre: "+ Arrays.toString(tNombre).toLowerCase());

        System.out.println("Vamos a vaciar la tabla nombre");
        tNombre = eliminarTabla(tNombre);mostrarTabla(tNombre);
        
        //Añade el valor 15 a la tabla de edades.
        System.out.println("Vamos a añadir 15 a la tabla edad");
        int quince = 15;
        insertar(tEdad,quince);
        mostrarTabla(tEdad);
        //Elimina el primer elemento de la tabla de alturas.

        //Calcula y muestra los valores mínimos y máximos de edad.
        System.out.println("Edad maxima: "+maximo(tEdad)+ " Edad minima: "+ minimo(tEdad));
        
        // Calcular y mostrar media altura
        double mediaAltura = media(tAltura);
        System.out.printf("Media altura = %.2f%n", mediaAltura);
        //%.2f → muestra dos decimales.
        //%n → realiza un salto de línea, como println
        
        
        //Ordenar y mostrar tabla
        Arrays.sort(tEdad);
        mostrarTabla(tEdad);
        
        
        
    }//cierre main
    static String[] insertar(String[] t, String dato) {
            t = Arrays.copyOf(t, t.length + 1);
            t[t.length - 1] = dato;
            return t;
        }
    static int[] insertar(int[] t, int dato) {
            t = Arrays.copyOf(t, t.length + 1);
            t[t.length - 1] = dato;
            return t;
        }
    static double[] insertar(double[] t, double dato) {
            t = Arrays.copyOf(t, t.length + 1);
            t[t.length - 1] = dato;
            return t;
        }
    static void mostrarTabla(int[] tabla) {
        System.out.println(Arrays.toString(tabla));
    }
    static void mostrarTabla(double[] tabla) {
        System.out.println(Arrays.toString(tabla));
    }
    static void mostrarTabla(String[] tabla) {
        System.out.println(Arrays.toString(tabla));
    }
    static String[] eliminarTabla(String[] tabla) {
        return Arrays.copyOf(tabla, 0);
    }
    public static int maximo(int t[]) {
        int maximo = t[0];
        for (int i = 1; i < t.length; i++) {
            if (t[i] > maximo) {
                maximo = t[i];
            }
        }
        return maximo;
    }
    public static int minimo(int t[]) {
        int minimo = t[0];
        for (int i = 1; i < t.length; i++) {
            if (t[i] < minimo) {
                minimo = t[i];
            }
        }
        return minimo;
    }
    
    public static double suma(double t[]) {
        double suma = 0;
        for (int i = 0; i < t.length; i++) {
            suma = suma + t[i];
        }
        return suma;
    }

    public static double media(double t[]) {
        return suma(t) / t.length;
    }




}// cierre del todo

/*
Funcion max, funcion min
funcion media pero con decimales
32
34

*/
