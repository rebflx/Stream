package ui;

public class Cancion {
    public final String titulo;
    public final String artista;
    public final String duracion;
    public final String emoji;

    public Cancion(String titulo, String artista, String duracion, String emoji) {
        this.titulo   = titulo;
        this.artista  = artista;
        this.duracion = duracion;
        this.emoji    = emoji;
    }

    @Override
    public String toString() {
        return emoji + "  " + titulo + " — " + artista;
    }
}
