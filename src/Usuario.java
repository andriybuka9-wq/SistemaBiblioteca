public class Usuario {

    private static int contador = 0;

    private int id;
    private String nombre;

    // Constructor PRO (sin id manual)
    public Usuario(String nombre) {
        this.id = ++contador;
        this.nombre = nombre;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    // Mostrar info
    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}