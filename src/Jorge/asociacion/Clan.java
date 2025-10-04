package Jorge.asociacion;

import java.sql.ClientInfoStatus;

public class Clan {
    private String nombre;
    private Jugador[] listaJugadores;
    private int rango;
    private String codigoClan;
    private String ubicacion;

    public Clan(String nombre, Jugador[] listaJugadores,int rango, String codigoClan, String ubicacion) {
        this.nombre = nombre;
        this.listaJugadores = listaJugadores;
        this.rango = rango;
        this.codigoClan = codigoClan;
        this.ubicacion = ubicacion;
    }
    public String getNombre() {
        return nombre;
    }
    public int getRango() {
        return rango;
    }

    public Jugador[] toListaJugadores() {
        return listaJugadores;
    }
    public String getCodigoClan() {
        return codigoClan;
    }
    public String getUbicacion() {
        return ubicacion;
    }
}
