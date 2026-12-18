package modulo2.biblioteca.modelo;

public class Libro extends ItemBiblioteca {
    private String autor;
    private String isbn;
    private int diasRetraso = 0;
    private final int MULTA = 500;

    public Libro(String titulo, int annio, String autor, String isbn) {
        super(titulo, annio);
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getDiasRetraso() {
        return diasRetraso;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setDiasRetraso(int diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * MULTA;
    }

    @Override
    public boolean prestar(Usuario u) {
        return true;
    }

    @Override
    public boolean devolver(Usuario u) {
        return true;
    }

    @Override
    public String toString() {
        return super.getId() + " - " + super.getTitulo() + " - " + this.getAutor() + " - " + super.getAnnio()
                + " - LIBRO";
    }
}
