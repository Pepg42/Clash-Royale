package Jorge.composicion;

import java.util.ArrayList;

public class Arena {
    private String nombreArena;
    private int nivelArena;
    private int copas;
    private ArrayList<Torre> torres;

    public Arena(String nombreArena, int nivelArena, int copas) {
        this.nombreArena = nombreArena;
        this.nivelArena = nivelArena;
        this.copas = copas;
        this.torres = new ArrayList<>();

        torres.add(new Torre("Torre rey",4000,200));
        torres.add(new Torre("Torre princesa izquierda",2000,50));
        torres.add(new Torre("Torre princesa derecha",2000,50));


    }
    public String getNombreArena() {
        return nombreArena;
    }
    public int getNivelArena() {
        return nivelArena;
    }
    public int getCopas() {
        return copas;
    }

    public void subiendoTorre() {
        System.out.println("Nombre torre: " + nombreArena + "\tNivel de la arena: " + nivelArena + "\tCopas: " + copas);
        System.out.println("Torres: ");
        for (Torre torre : torres) {
            torre.mostrarTorre();
        }
    }
}

