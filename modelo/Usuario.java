package modulo2.biblioteca.modelo;

public class Usuario {
    private int contador = 0;
    private final int id;
    private String nombre;
    private String email;
    private ItemBiblioteca[] prestados = new ItemBiblioteca[3];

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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPrestados(ItemBiblioteca[] prestados) {
        this.prestados = prestados;
    }
}
