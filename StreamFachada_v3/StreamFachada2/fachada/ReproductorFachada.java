package fachada;

import subsistemas.*;
import java.util.function.Consumer;

public class ReproductorFachada {

    private final ServicioAutenticacion auth;
    private final BuscadorCanciones     buscador;
    private final VerificadorLicencias  licencias;
    private final DescargadorAudio      descargador;
    private final ControlVolumen        volumen;
    private final ReproductorAudio      reproductor;

    private final String usuario;
    private byte[] audioActual;
    private Consumer<String[]> logCallback;

    public ReproductorFachada(String usuario) {
        this.usuario     = usuario;
        this.auth        = new ServicioAutenticacion();
        this.buscador    = new BuscadorCanciones();
        this.licencias   = new VerificadorLicencias();
        this.descargador = new DescargadorAudio();
        this.volumen     = new ControlVolumen();
        this.reproductor = new ReproductorAudio();
    }

    public void setLogCallback(Consumer<String[]> callback) {
        this.logCallback = callback;
    }

    public boolean reproducir(String nombreCancion) {
        log("Fachada", "reproducir(\"" + nombreCancion + "\")");

        if (!auth.verificarSesion(usuario)) {
            log("Fachada", "ERROR: Sesión expirada");
            return false;
        }
        logUI("Auth", "Sesión activa ✓");

        if (!auth.tieneSuscripcion(usuario)) {
            log("Fachada", "ERROR: Sin suscripción");
            return false;
        }
        logUI("Auth", "Suscripción Premium ✓");

        String idCancion = buscador.buscar(nombreCancion);
        logUI("Buscador", "Encontrado → " + idCancion);

        if (!licencias.verificar(idCancion)) {
            log("Fachada", "ERROR: Sin licencia en tu región");
            return false;
        }
        logUI("Licencias", "Licencia disponible ✓");

        audioActual = descargador.descargar(idCancion);
        logUI("Descarga", "Audio descargado ✓");

        logUI("Volumen", "Nivel: " + volumen.getNivel() + "%");
        reproductor.reproducir(audioActual, volumen.getNivel());
        logUI("Reproductor", "Reproduciendo a " + volumen.getNivel() + "%");

        log("Fachada", "\"" + nombreCancion + "\" reproduciéndose ");
        return true;
    }

    public void pausar() {
        log("Fachada", "pausar()");
        reproductor.pausar();
        logUI("Reproductor", "Pausado ✓");
    }

    public void detener() {
        log("Fachada", "detener()");
        reproductor.detener();
        logUI("Reproductor", "Detenido ✓");
        audioActual = null;
    }

    public void ajustarVolumen(int nivel) {
        volumen.ajustar(nivel);
        logUI("Volumen", "Ajustado a " + nivel + "%");
    }

    public int getVolumen() { return volumen.getNivel(); }

    private void log(String origen, String msg) {
        System.out.println("[" + origen + "] " + msg);
        if (logCallback != null) logCallback.accept(new String[]{origen, msg});
    }

    private void logUI(String sub, String msg) {
        if (logCallback != null) logCallback.accept(new String[]{sub, msg});
    }
}
