package clases;
public class Cambio {
    double precio, dinero, cambio;

    // Constructor
    Cambio(double precio, double dinero) {
        this.precio = precio;
        this.dinero = dinero;
        this.cambio = dinero - precio;
    }

    // Metodos
    public void mostrarCambio() {
        if (dinero >= precio) {
            System.out.println("");
            System.out.println("Cambio total: " + cambio + "€");

            // Billetes y monedas disponibles
            double[] billetes = {50, 20, 10, 5, 2, 1, 0.50, 0.20, 0.10, 0.05, 0.02, 0.01};

            for (int i = 0; i < billetes.length; i++) {
                int cantidad = 0;
                if (cambio >= billetes[i]) {
                    do {
                        cambio = Math.round((cambio - billetes[i]) * 100.0) / 100.0;
                        cantidad++;
                    } while (cambio >= billetes[i]);
                    System.out.println(cantidad + " de " + billetes[i] + "€");
                }
            }
        } else {
            System.out.println("ERROR, dinero insuficiente");
        }
    }
}
