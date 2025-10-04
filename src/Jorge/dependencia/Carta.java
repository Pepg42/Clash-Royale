package Jorge.dependencia;

public class Carta {
    private String nombrePerdonaje;
    private int nivel;
    private int elixirCosto;

    public Carta(String nombrePerdonaje, int nivel, int elixir) {
        this.nombrePerdonaje = nombrePerdonaje;
        this.nivel = nivel;
        this.elixirCosto = elixirCosto;
    }
    public String getNombrePerdonaje() {
        return nombrePerdonaje;
    }
    public int getNivel() {
        return nivel;
    }
    public int getElixirCosto() {
        return elixirCosto;
    }
}
