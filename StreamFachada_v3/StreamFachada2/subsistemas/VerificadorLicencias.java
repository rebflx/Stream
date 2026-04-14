package subsistemas;

public class VerificadorLicencias {

    public boolean verificar(String idCancion) {
        sleep(300);
        log("Verificando licencia para: " + idCancion + "...");
        log("Disponible en tu región ✓");
        return true;
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private void log(String msg) {
        System.out.println("[Licencias] " + msg);
    }
}
