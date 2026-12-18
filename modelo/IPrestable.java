package modulo2.biblioteca.modelo;

public interface IPrestable {
    boolean prestar(Usuario u);

    boolean devolver(Usuario u);
}
