package maquina_snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {

    public static void main(String[] args) {
        maquinaSnacks();
    }

    public static void maquinaSnacks(){
        boolean salir = false;
        Scanner input = new Scanner(System.in);
        List<Snack> product = new ArrayList<>();

        System.out.println("*** Maquina de Snacks ***");
        Snacks.mostrarSnacks();
        while (!salir) {
            try{
                int opcion = mostrarMenu(input);
                salir = ejecutarOpciones(opcion, input, product);
            }catch(Exception e){
                System.out.println("Ocurrio un error " + e.getMessage());
            }finally{
                System.out.println();
            }
        }
    }

    private static int mostrarMenu(Scanner input){
        System.out.println("""
                Menu:
                1. Comprar
                2. Ver ticket
                3. Agregar Snack
                4. Salir
                """);
     return Integer.parseInt(input.nextLine());
    }

    private static boolean ejecutarOpciones(int opcion, Scanner input, List<Snack> product){
        var salir = false;
        switch (opcion) {
            case 1 -> comprarSnacks(input, product);
            case 2 -> mostrarTicket(product);
            case 3 -> agregarSnacks(input);
            case 4 -> salir = true;
        }
        return salir;
    }

    private static void comprarSnacks(Scanner input, List<Snack> product){
        System.out.println("Que Snack deseas comprar? (id)");
        var idSnack = Integer.parseInt(input.nextLine());
        var snackExiste = false;
        for(var snack : Snacks.getSnacks()){
            if (idSnack == snack.getIdSnacks()) {
                product.add(snack);
                System.out.println("Snack agregado" + snack);
                snackExiste = true;
                break;
            } 

            if (!snackExiste){
                System.out.println("Id de snack no encontrado" + idSnack);
            }
        }
    }

    private static void mostrarTicket(List<Snack> product){
        var ticket = "***Ticket de Compra***";
        var total = 0.0;
        for(var producto : product){
            ticket  += "\n\t-" + producto.getNombre() + " - $" + producto.getPrecio();
            total  += producto.getPrecio();
        }
        ticket += "\n\tTotal -> $" + total;
        System.out.println(ticket);
    }

    private static void agregarSnacks(Scanner input){
        System.out.print("Nombre del Snack: ");
        var nombre = input.nextLine();
        System.out.print("Precio del Snack: ");
        var precio = Double.parseDouble(input.nextLine());
        Snacks.agregarSnacks(new Snack(nombre, precio));
        System.out.println("Se ha agregadop correctamente el Snack");
        Snacks.mostrarSnacks();
    }
}