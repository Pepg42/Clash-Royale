package Jorge.agregacion;

public class Carta {
    private String nombrePerdonaje;
    private int nivel;
    private int elixir;

    public Carta(String nombrePerdonaje, int nivel, int elixir) {
        this.nombrePerdonaje = nombrePerdonaje;
        this.nivel = nivel;
        this.elixir = elixir;
    }
    public String getNombrePerdonaje() {
        return nombrePerdonaje;
    }
    public int getNivel() {
        return nivel;
    }
    public int getElixir() {
        return elixir;
    }

    public void mostrarCartas(){
        System.out.println("==================================");
        System.out.println("\tPersonaje: " + nombrePerdonaje);
        System.out.println("\tNivel: " + nivel);
        System.out.println("\tElixir: " + elixir);
    }
}
