package Jorge.agregacion;

import java.util.ArrayList;
import java.util.Arrays;

public class Mazo {
    private String jugador;
    private double promedioElixir;
    private ArrayList<Carta> cartas;


    public Mazo(String jugador, double promedioElixir) {
        this.jugador = jugador;
        this.promedioElixir = promedioElixir;
        this.cartas = new ArrayList<>();
    }
    public String getJugador() {
        return jugador;
    }

    public double getPromedioElixir() {
        return promedioElixir;
    }

    public void añadirCarta(Carta c) {
        cartas.add(c);
    }
    public void mostrarMazo(){
        System.out.println("\t Mazo de " + jugador + ":");
        for (Carta c : cartas) {
            c.mostrarCartas();
        }

    }
}
