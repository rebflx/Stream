package subsistemas;

public class ControlVolumen {

    private int nivel = 70;

    public void ajustar(int nuevoNivel) {
        this.nivel = nuevoNivel;
        log("Volumen ajustado a: " + nivel + "% ✓");
    }

    public int getNivel() {
        return nivel;
    }

    private void log(String msg) {
        System.out.println("[Volumen] " + msg);
    }
}
