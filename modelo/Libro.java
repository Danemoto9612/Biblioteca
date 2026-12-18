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
        this.setEstado(EstadoItem.PRESTADO);
        u.setPrestados(u.getPrestados()[u.getLenPrestados()] = this);
        u.setLenPrestados(u.getLenPrestados() + 1);
        return true;
    }

    @Override
    public boolean devolver(Usuario u) {
        this.setEstado(EstadoItem.DISPONIBLE);
        u.setPrestados(u.getPrestados()[u.getLenPrestados()] = null);
        u.setLenPrestados(u.getLenPrestados() - 1);
        return true;
    }

    @Override
    public String toString() {
        String titulo = limitarTexto(super.getTitulo(), 28);
        String autor = limitarTexto(this.getAutor(), 20);

        return String.format("| %-5s | %-28s | %-20s | %-6d | %-8s |",
                super.getId(),
                titulo,
                autor,
                super.getAnnio(),
                "LIBRO");
    }

    private String limitarTexto(String texto, int max) {
        if (texto == null)
            return "";
        return texto.length() > max ? texto.substring(0, max - 3) + "..." : texto;
    }
}
