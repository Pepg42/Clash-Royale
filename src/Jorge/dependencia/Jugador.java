package Jorge.dependencia;

public class Jugador {
   private String nombreJugador;
   private int trofeos;
   private int victorias;
   private int derrotas;
   private int elixirDisponible;
   public Jugador(String nombreJugador, int trofeos, int victorias, int derrotas, int elixirDisponible) {
       this.nombreJugador = nombreJugador;
       this.trofeos = trofeos;
       this.victorias = victorias;
       this.derrotas = derrotas;
       this.elixirDisponible = elixirDisponible;
   }
   public String getNombreJugador() {
       return nombreJugador;
   }
   public int getTrofeos() {
       return trofeos;
   }
   public int getVictorias() {
       return victorias;
   }
   public int getDerrotas() {
       return derrotas;
   }
    public void usarCarta(Carta carta) {
       if(carta.getElixirCosto() <= elixirDisponible){
           System.out.println(nombreJugador + " uso la carta " + carta.getNombrePerdonaje() + " en batalla");
           elixirDisponible -= carta.getElixirCosto();
           System.out.println("Elixir disponible: " + elixirDisponible);

       } else{
           System.out.println(nombreJugador + "no tiene suficiente elixir para jugar " + carta.getNombrePerdonaje());
       }

    }
}
