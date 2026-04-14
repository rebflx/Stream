package subsistemas;

public class BuscadorCanciones {

    public String buscar(String nombreCancion) {
        sleep(350);
        log("Buscando \"" + nombreCancion + "\" en el catálogo...");
        String id = "SONG_" + nombreCancion.replace(" ", "_").toUpperCase();
        log("Encontrado → ID: " + id + " ✓");
        return id;
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private void log(String msg) {
        System.out.println("[Buscador] " + msg);
    }
}
