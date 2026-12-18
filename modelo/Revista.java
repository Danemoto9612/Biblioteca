package modulo2.biblioteca.modelo;

public class Revista extends ItemBiblioteca {
    private int numeroEdicion;
    private int diasRetraso = 0;
    private final int MULTA = 200;

    public Revista(String titulo, int annio, int numeroEdicion) {
        super(titulo, annio);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public int getDiasRetraso() {
        return diasRetraso;
    }

    public void setDiasRetraso(int diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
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
        u.setPrestados(u.getPrestados()[u.getLenPrestados()]);
        u.setLenPrestados(u.getLenPrestados() - 1);
        return true;
    }

    @Override
    public String toString() {
        return super.getId() + " - " + super.getTitulo() + " - " + super.getAnnio() + " - " + this.getNumeroEdicion()
                + " - REVISTA";
    }
}
