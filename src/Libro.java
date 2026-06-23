public class Libro {

    private static int contador = 0;

    private int id;
    private String titulo;
    private String autor;
    private boolean disponible;

    // Constructor PRO (sin id manual)
    public Libro(String titulo, String autor) {
        this.id = ++contador;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Setter
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Mostrar info
    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", disponible=" + disponible +
                '}';
    }
}