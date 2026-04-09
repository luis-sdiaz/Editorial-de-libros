import java.text.NumberFormat;
import java.util.Locale;

public class Publicacion {
    private String titulo;
    private double precio;

    private static final NumberFormat FORMATO_MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public Publicacion() {
    }

    public Publicacion(String titulo, double precio) {
        this.titulo = titulo;
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    protected String getPrecioFormateado() {
        return FORMATO_MONEDA.format(precio);
    }

    @Override
    public String toString() {
        return """
                Publicación
                ----------------------------------------
                Título: %s
                Precio: %s
                """.formatted(titulo, getPrecioFormateado());
    }
}
