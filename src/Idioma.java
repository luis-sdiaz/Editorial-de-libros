public enum Idioma {
    ESPANOL("Español"),
    INGLES("Inglés"),
    PORTUGUES("Portugués");

    private final String nombreMostrado;

    Idioma(String nombreMostrado) {
        this.nombreMostrado = nombreMostrado;
    }

    @Override
    public String toString() {
        return nombreMostrado;
    }
}
