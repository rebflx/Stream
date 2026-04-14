package subsistemas;

public class ServicioAutenticacion {

    public boolean verificarSesion(String usuario) {
        sleep(300);
        log("Verificando sesión de: " + usuario + "...");
        log("Sesión activa ✓");
        return true;
    }

    public boolean tieneSuscripcion(String usuario) {
        sleep(250);
        log("Comprobando suscripción de: " + usuario + "...");
        log("Suscripción Premium activa ✓");
        return true;
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private void log(String msg) {
        System.out.println("[Auth] " + msg);
    }
}
