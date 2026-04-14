package subsistemas;

public class ReproductorAudio {

    public void reproducir(byte[] audio, int volumen) {
        log("Reproduciendo a " + volumen + "% de volumen ✓");
    }

    public void pausar() {
        log("Reproducción pausada ✓");
    }

    public void detener() {
        log("Reproducción detenida ✓");
    }

    private void log(String msg) {
        System.out.println("[Reproductor] " + msg);
    }
}
