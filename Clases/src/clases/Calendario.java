package clases;

public class Calendario {
    int año, mes, dia;

    // Constructor
    Calendario(int año, int mes, int dia) {
        if (fechaCorrecta(año, mes, dia)) {
            this.año = año;
            this.mes = mes;
            this.dia = dia;
        } else {
            throw new IllegalArgumentException("La fecha introducida no es correcta");
        }
    }

    // Comprueba si la fecha existe
    private boolean fechaCorrecta(int año, int mes, int dia) {
        if (año == 0 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }

        int diasMes = 31;

        switch (mes) {
            case 4, 6, 9, 11 -> diasMes = 30;
            case 2 -> diasMes = 28;
        }

        return dia <= diasMes;
    }

    // Metodos
    public void mostrar() {
        System.out.println("Hoy es: " + dia + "/" + mes + "/" + año);
    }

    public void incrementarMes() {
        mes++;

        if (mes > 12) {
            mes = 1;
            incrementarAño(1);
        }

        if (dia > 28 && mes == 2) {
            dia = 28;
        } else if (dia > 30 && (mes == 4 || mes == 6 || mes == 9 || mes == 11)) {
            dia = 30;
        }
    }

    public void incrementarDia() {
        dia++;

        int diasMes = 31;
        switch (mes) {
            case 4, 6, 9, 11 -> diasMes = 30;
            case 2 -> diasMes = 28;
        }

        if (dia > diasMes) {
            dia = 1;
            incrementarMes();
        }
    }

    public void incrementarAño(int cantidad) {
        int añoReal = año;

        if (añoReal < 0) {
            añoReal++;
        }

        añoReal += cantidad;

        if (añoReal <= 0) {
            año = añoReal - 1;
        } else {
            año = añoReal;
        }
    }

    public boolean iguales(Calendario otraFecha) {
        return dia == otraFecha.dia && mes == otraFecha.mes && año == otraFecha.año;
    }

    public int getAño() {
        return año;
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }
}
