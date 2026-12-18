package modulo2.biblioteca.modelo;

public abstract class ItemBiblioteca implements IPrestable{
    private static int contador = 1;
    private final int id;
    private String titulo;
    private int annio;
    EstadoItem estado;

    public ItemBiblioteca(String titulo, int annio) {
        this.id = contador++;
        this.titulo = titulo;
        this.annio = annio;
        this.estado = EstadoItem.DISPONIBLE;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnnio() {
        return annio;
    }

    public EstadoItem getEstado() {
        return estado;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAnnio(int annio) {
        this.annio = annio;
    }

    public void setEstado(EstadoItem estado) {
        this.estado = estado;
    }

    public abstract double calcularMulta(int diasRetraso);
}
