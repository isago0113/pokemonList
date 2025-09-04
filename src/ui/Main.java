package ui;

import java.util.Scanner;
import model.Controller;

public class Main {

    private Controller controller;
    private Scanner scanner;

    public Main() {
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    private void run() {
        String in;
        System.out.print("Ingrese la cantidad de pokemones que desea crear: ");
        in = scanner.nextLine();
        int nPokemones = Integer.parseInt(in);

        System.out.print("ingrese el nombre del pokemon: ");
        String pokemonName = scanner.nextLine();

        controller = new Controller(nPokemones, pokemonName);

        for (int i = 0; i < nPokemones; i++) {
            System.out.print("Ingrese el nombre del pokemon" + (i + 1) + ": ");
            String name = scanner.nextLine();
            
            System.out.println("selecciones el tipo de pokemon:");
            System.out.println("1. agua");
            System.out.println("2. planta");
            System.out.println("3. hielo");
            System.out.println("4. hierro");
            System.out.println("5. fuego");
            System.out.print("Enter type number (1-5): ");
            in = scanner.nextLine();
            int typeChoice = Integer.parseInt(in);
            
            String pokemonType = "";
            if (typeChoice == 1) {
                pokemonType = "agua";
            } else if (typeChoice == 2) {
                pokemonType = "planta";
            } else if (typeChoice == 3) {
                pokemonType = "hielo";
            } else if (typeChoice == 4) {
                pokemonType = "hierro";
            } else if (typeChoice == 5) {
                pokemonType = "fuego";
            } else {
                pokemonType = "normal";
            }
            
            controller.addPerson(i, name, pokemonType);
        }

        // Now you can use the controller to interact with the model
        System.out.println("Pokemon Group: " + controller.getPokemon().getName());
        for (int i = 0; i < controller.getPersons().length; i++) {
            System.out.println("Pokemon: " + controller.getPerson(i).getName() + ", Type: " + controller.getPerson(i).getPokemonType());
        }

        scanner.close();
    }
}