package modulo2.biblioteca.modelo;

public class Usuario {
    private static int contador = 1;
    private final int id;
    private String nombre;
    private String email;
    private ItemBiblioteca[] prestados = new ItemBiblioteca[3];
    private int lenPrestados = 0;

    public Usuario(String nombre, String email) {
        this.id = contador++;
        this.nombre = nombre;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public ItemBiblioteca[] getPrestados() {
        return prestados;
    }

    public int getLenPrestados() {
        return lenPrestados;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPrestados(ItemBiblioteca prestado) {
        this.prestados[lenPrestados] = prestado;
    }

    public void setLenPrestados(int lenPrestados) {
        this.lenPrestados = lenPrestados;
    }

    @Override
    public String toString() {
        return this.getNombre() + this.prestados[0];
    }
}
