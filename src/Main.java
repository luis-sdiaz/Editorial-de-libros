import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarEncabezado();

        Libro libro = crearLibro();
        Disco disco = crearDisco();
        Video video = crearVideo();

        List<Publicacion> publicaciones = new ArrayList<>();
        publicaciones.add(libro);
        publicaciones.add(disco);
        publicaciones.add(video);

        System.out.println("\n========================================");
        System.out.println("      PUBLICACIONES REGISTRADAS");
        System.out.println("========================================");

        for (int i = 0; i < publicaciones.size(); i++) {
            System.out.println("Registro #" + (i + 1));
            System.out.println(publicaciones.get(i));
        }

        System.out.println("========================================");
        System.out.println(" MOSTRAR CON MÉTODO GENÉRICO");
        System.out.println("========================================");

        mostrarElemento(libro);
        mostrarElemento(disco);
        mostrarElemento(video);
    }

    public static void mostrarEncabezado() {
        System.out.println("========================================");
        System.out.println("     SISTEMA DE PUBLICACIONES");
        System.out.println("========================================");
    }

    public static Libro crearLibro() {
        System.out.println("\n--- Registro de Libro ---");
        String titulo = leerTexto("Ingrese el título del libro: ");
        double precio = leerDouble("Ingrese el precio del libro: ");
        int numeroPaginas = leerEntero("Ingrese el número de páginas: ");
        int anioPublicacion = leerEntero("Ingrese el año de publicación: ");

        return new Libro(numeroPaginas, anioPublicacion, titulo, precio);
    }

    public static Disco crearDisco() {
        System.out.println("\n--- Registro de Disco ---");
        String titulo = leerTexto("Ingrese el título del disco: ");
        double precio = leerDouble("Ingrese el precio del disco: ");
        float duracionMinutos = leerFloat("Ingrese la duración en minutos: ");

        return new Disco(duracionMinutos, titulo, precio);
    }

    public static Video crearVideo() {
        System.out.println("\n--- Registro de Video ---");
        String titulo = leerTexto("Ingrese el título del video: ");
        double precio = leerDouble("Ingrese el precio del video: ");
        Idioma idioma = leerIdioma();
        double duracionHoras = leerDouble("Ingrese la duración en horas: ");

        return new Video(idioma, duracionHoras, titulo, precio);
    }

    public static <T extends Publicacion> void mostrarElemento(T elemento) {
        System.out.println(elemento);
    }

    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine());
                if (valor < 0) {
                    System.out.println("Error: ingrese un número entero positivo.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor < 0) {
                    System.out.println("Error: ingrese un valor positivo.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número válido.");
            }
        }
    }

    public static float leerFloat(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                float valor = Float.parseFloat(scanner.nextLine());
                if (valor < 0) {
                    System.out.println("Error: ingrese un valor positivo.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número válido.");
            }
        }
    }

    public static Idioma leerIdioma() {
        while (true) {
            System.out.println("Seleccione el idioma del video:");
            System.out.println("1. Español");
            System.out.println("2. Inglés");
            System.out.println("3. Portugués");
            System.out.print("Opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    return Idioma.ESPANOL;
                case "2":
                    return Idioma.INGLES;
                case "3":
                    return Idioma.PORTUGUES;
                default:
                    System.out.println("Error: opción no válida.");
            }
        }
    }
}
