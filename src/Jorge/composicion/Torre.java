package Jorge.composicion;

public class Torre {
    private String tipo;
    private int puntosVida;
    private int dañoDisparo;

    public Torre(String tipo, int puntosVida, int dañoDisparo) {
        this.tipo = tipo;
        this.puntosVida = puntosVida;
        this.dañoDisparo = dañoDisparo;
    }
    public String getTipo() {
        return tipo;
    }
    public int getPuntosVida() {
        return puntosVida;
    }
    public int getDañoDisparo(){
        return dañoDisparo;
    }
    public void mostrarTorre() {
        System.out.println("========================");
        System.out.println("Tipo: " + tipo);
        System.out.println("Vida: " + puntosVida);
        System.out.println("Daño: " + dañoDisparo);
    }
}
