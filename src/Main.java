import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        // Datos de prueba
        biblioteca.agregarLibro(new Libro(1, "El Principito", "Saint-Exupéry"));
        biblioteca.agregarLibro(new Libro(2, "Harry Potter", "J.K. Rowling"));

        biblioteca.agregarUsuario(new Usuario(1, "Andriy"));
        biblioteca.agregarUsuario(new Usuario(2, "Juan"));

        int opcion;

        do {
            System.out.println("\n--- SISTEMA BIBLIOTECA ---");
            System.out.println("1. Ver libros disponibles");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Ver préstamos");
            System.out.println("0. Salir");
            System.out.print("Elegir opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    biblioteca.mostrarLibrosDisponibles();
                    break;

                case 2:
                    System.out.print("ID libro: ");
                    int idPrestar = sc.nextInt();

                    System.out.print("ID usuario: ");
                    int idUserP = sc.nextInt();

                    Usuario usuarioP = biblioteca.buscarUsuario(idUserP);

                    if (usuarioP != null) {
                        biblioteca.prestarLibro(idPrestar, usuarioP);
                    } else {
                        System.out.println("Usuario no encontrado");
                    }
                    break;

                case 3:
                    System.out.print("ID libro: ");
                    int idDevolver = sc.nextInt();

                    System.out.print("ID usuario: ");
                    int idUserD = sc.nextInt();

                    Usuario usuarioD = biblioteca.buscarUsuario(idUserD);

                    if (usuarioD != null) {
                        biblioteca.devolverLibro(idDevolver, usuarioD);
                    } else {
                        System.out.println("Usuario no encontrado");
                    }
                    break;

                case 4:
                    biblioteca.mostrarPrestamosActivos();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}