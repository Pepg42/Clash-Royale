package Jorge.asociacion;

public class Jugador {
    private String nombreJugador;
    private int arena;
    private int cantidadCopas;
    private String StickNameId;
    public Jugador(String nombre, int arena, int cantidadCopas, String StickNameId) {
        this.nombreJugador = nombre;
        this.arena = arena;
        this.cantidadCopas = cantidadCopas;
        this.StickNameId = StickNameId;
    }

    public String getNombreCuenta() {
        return nombreJugador;
    }
    public int getArena() {
        return arena;
    }
    public int getCantidadCopas() {
        return cantidadCopas;
    }
    public String getStickNameId() {
        return StickNameId;
    }

}
