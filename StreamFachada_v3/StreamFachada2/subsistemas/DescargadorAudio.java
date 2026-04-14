package subsistemas;

public class DescargadorAudio {

    public byte[] descargar(String idCancion) {
        sleep(400);
        log("Conectando con servidores...");
        sleep(400);
        log("Descargando: " + idCancion + "...");
        sleep(400);
        log("Audio descargado correctamente ✓");
        return new byte[]{1, 2, 3};
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private void log(String msg) {
        System.out.println("[Descarga] " + msg);
    }
}
