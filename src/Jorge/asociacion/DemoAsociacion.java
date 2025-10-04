package Jorge.asociacion;

import java.util.ArrayList;

public class DemoAsociacion {
    public static void main(String[] args) {
        Jugador[] jugadores = new Jugador[10];
        jugadores[0] = new Jugador("pepitoXD",20,20000,"COLIDER");
        jugadores[1] = new Jugador("LosPapus",15,50000,"LIDER");
        jugadores[2] = new Jugador("RataTui",30,30000,"VETERANO");


        Clan sala = new Clan("DRAGON BALL",jugadores,5200,"#QRLARAVYU","BOLIVIA");

        System.out.println("=======CLAN========");
        System.out.println(sala.getNombre() + "\nEl clan de los dioses , sera expulsado si no cumple los reglamentos.\nSi el clan esta lleno unete a Dragon Ball Super clan gemelo de Dragon Ball.");
        System.out.println("     Puntos del Clan: " + sala.getRango());
        System.out.println("     Ubicacion: " + sala.getUbicacion());
        System.out.println("     Codigo del Clan: " + sala.getCodigoClan());
        System.out.println("Mensaje  " + "Ajustes   " + "        Abandonar");
        System.out.println(" 1 " + jugadores[0].getNombreCuenta() + "     Arena: " + jugadores[0].getArena() + "  Copas: " +  jugadores[0].getCantidadCopas() + "\n" + jugadores[0].getStickNameId());
        System.out.println(" 2 " + jugadores[1].getNombreCuenta() + "     Arena: " + jugadores[1].getArena() + "  Copas: " +  jugadores[1].getCantidadCopas() + "\n" + jugadores[1].getStickNameId());
        System.out.println(" 3 " + jugadores[2].getNombreCuenta() + "     Arena: " + jugadores[2].getArena() + "  Copas: " +  jugadores[2].getCantidadCopas() + "\n" + jugadores[2].getStickNameId());

    }
}
