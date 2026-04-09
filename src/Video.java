public class Video extends Publicacion {
    private Idioma idioma;
    private double duracionHoras;

    public Video() {
    }

    public Video(Idioma idioma, double duracionHoras) {
        this.idioma = idioma;
        this.duracionHoras = duracionHoras;
    }

    public Video(Idioma idioma, double duracionHoras, String titulo, double precio) {
        super(titulo, precio);
        this.idioma = idioma;
        this.duracionHoras = duracionHoras;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public void setIdioma(Idioma idioma) {
        this.idioma = idioma;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return """
                Video
                ----------------------------------------
                Título: %s
                Precio: %s
                Idioma: %s
                Duración en horas: %.2f
                """.formatted(
                getTitulo(),
                getPrecioFormateado(),
                idioma,
                duracionHoras
        );
    }
}
