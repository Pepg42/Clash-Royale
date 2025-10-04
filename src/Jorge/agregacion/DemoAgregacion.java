/**
*Definición: Un objeto contiene a otros, pero los contenidos pueden existir por separado.
*Ejemplo (Clash Royale):
*Un Mazo contiene varias Cartas, pero esas Cartas también pueden existir fuera del mazo
        (ejemplo: puedes tener la carta de “Montapuercos” en distintos mazos).
*Tarea: Implementa en Java la relación entre Mazo y Carta como agregación.
*/


package Jorge.agregacion;

import java.util.ArrayList;

public class DemoAgregacion {
    public static void main(String[] args) {
        ArrayList<Carta> cartas = new ArrayList<Carta>();
        cartas.add(new Carta("Ejercito de esqueletos",8,3));
        cartas.add(new Carta("Bebe dragon",8,4));
        cartas.add(new Carta("Valquiria",7,4));
        cartas.add(new Carta("Flechas",7,3));
        cartas.add(new Carta("Barril de duendes",7,3));
        cartas.add(new Carta("Mago",5,5));
        cartas.add(new Carta("Mini P.E.K.A",7,4));
        cartas.add(new Carta("Torre infernal",4,5));

        Mazo m = new Mazo("Jogre",3.9);

        for (Carta c : cartas) {
            m.añadirCarta(c);
        }
        m.mostrarMazo();
    }
}
