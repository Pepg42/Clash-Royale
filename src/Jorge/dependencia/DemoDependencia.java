package Jorge.dependencia;

public class DemoDependencia {
    public static void main(String[] args) {
        Jorge.dependencia.Jugador j = new Jugador("Jorge", 1000,1500,900,4);

        Carta c1 = new Carta("Bebe dragon", 8, 4);
        Carta c2 = new Carta("Ejercito de esqueletos", 8, 3);
        Carta c3 = new Carta("Caballero", 7, 3);
        Carta c4 = new Carta("Gigante", 7, 5);
        Carta c5 = new Carta("Barbaros", 5, 5);
        Carta c6 = new Carta("Megaesbirro", 6, 3);
        Carta c7 = new Carta("Jaula del forzudo", 6, 4);
        Carta c8 = new Carta("Espiritu de fuego", 5, 8);

        j.usarCarta(c1);
        j.usarCarta(c2);
        j.usarCarta(c3);
    }
}
