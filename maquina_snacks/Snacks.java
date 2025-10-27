package maquina_snacks;

import java.util.ArrayList;
import java.util.List;

public class Snacks {

    private static final List<Snack> snacks;

    static{
        snacks = new ArrayList<>();
        snacks.add(new Snack("Papas Fritas", 0.50));
        snacks.add(new Snack("Galletas", 1.25));
        snacks.add(new Snack("Chocolatina", 1.00));
        snacks.add(new Snack("Refresco", 1.00));
    }

    public static void agregarSnacks(Snack snack){
        snacks.add(snack);
    }

    public static void mostrarSnacks(){
        String inventarioSnacks = "";
        for(Snack snack : snacks){ // Recorre la lista de snacks
            inventarioSnacks += snack.toString() + "\n-------------------\n";
        }
        System.out.println("Snacks del Inventario:\n" + inventarioSnacks);
    }

    public static List<Snack> getSnacks() {
        return snacks;
    }

}
