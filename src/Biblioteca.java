import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }

    // =========================
    // MOSTRAR LIBROS
    // =========================
    public void mostrarLibrosDisponibles() {

        System.out.println("Libros disponibles:");

        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println(libro);
            }
        }
    }

    // =========================
    // BUSCAR USUARIO
    // =========================
    public Usuario buscarUsuario(int id) {

        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }

        return null;
    }

    // =========================
    // MOSTRAR PRESTAMOS
    // =========================
    public void mostrarPrestamosActivos() {

        System.out.println("Préstamos activos:");

        for (Prestamo prestamo : prestamos) {
            System.out.println(prestamo);
        }
    }

    // =========================
    // AGREGAR LIBRO
    // =========================
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    // =========================
    // AGREGAR USUARIO
    // =========================
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // =========================
    // PRESTAR LIBRO (PRO)
    // =========================
    public boolean prestarLibro(int idLibro, Usuario usuario) {

        if (usuario == null) {
            System.out.println("Usuario inválido");
            return false;
        }

        for (Libro libro : libros) {

            if (libro.getId() == idLibro) {

                if (!libro.isDisponible()) {
                    System.out.println("El libro no está disponible.");
                    return false;
                }

                libro.setDisponible(false);

                Prestamo prestamo = new Prestamo(libro, usuario);
                prestamos.add(prestamo);

                System.out.println("Préstamo realizado con éxito.");
                return true;
            }
        }

        System.out.println("Libro no encontrado.");
        return false;
    }

    // =========================
    // DEVOLVER LIBRO (PRO)
    // =========================
    public boolean devolverLibro(int idLibro, Usuario usuario) {

        if (usuario == null) {
            System.out.println("Usuario inválido");
            return false;
        }

        for (Prestamo prestamo : prestamos) {

            if (prestamo.getLibro().getId() == idLibro &&
                    prestamo.getUsuario().getId() == usuario.getId()) {

                prestamo.getLibro().setDisponible(true);
                prestamos.remove(prestamo);

                System.out.println("Libro devuelto con éxito.");
                return true;
            }
        }

        System.out.println("Préstamo no encontrado.");
        return false;
    }
}