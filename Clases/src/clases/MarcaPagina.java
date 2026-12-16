package clases;

public class MarcaPagina {
    String titulo;
    int pagina = 1;
    int totalPaginas;

    // Metodos
    public void incrementarPagina() {
        if (pagina < totalPaginas) {
            pagina++;
        }
    }

    public int mostrarPagina() {
        return pagina;
    }

    public void reiniciar() {
        pagina = 1;
    }
}
