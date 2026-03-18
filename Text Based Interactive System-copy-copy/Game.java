
/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Game {
    private GameState gameState;
    private CommandParser parser;
    private Player player;

    public Game() {
        gameState = new GameState();
        player = new Player();

        Location chamber = new Location(
            "You stand in a dark chapel chamber where ash gathers between cracked flagstones."
        );

        Location corridor = new Location(
            "A narrow stone passage stretches ahead, damp with age and marked with worn carvings."
        );

        Location reliquary = new Location(
            "A sealed reliquary chamber houses ancient relics beneath cold and silent air."
        );

        Location crypt = new Location(
            "You descend into a shadowed crypt where old bones lie beneath cracked stone."
        );

        // Exits
        chamber.setExit("north", corridor);
        chamber.setExit("east", reliquary);

        corridor.setExit("south", chamber);
        corridor.setExit("north", crypt);

        crypt.setExit("south", corridor);

        reliquary.setExit("west", chamber);

        // Items
        chamber.addItem(new Item("Iron Chapel Key"));
        corridor.addItem(new Item("Fading Torch"));
        reliquary.addItem(new Item("Ashen Relic"));
        crypt.addItem(new Item("Ancient Coin"));

        // NPC
        crypt.setNPC(new NPC(
            "Ash Priest",
            "Only iron and faith open sealed paths. The relic waits beyond the eastern door."
        ));

        // Starting location
        gameState.setCurrentLocation(chamber);

        // Parser
        parser = new CommandParser(gameState, player);
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Text RPG.");
        System.out.println("Type 'look' to inspect your surroundings.");
        System.out.println("Type 'help' to view commands.");
        System.out.println("Type 'inventory' to view your items.");
        System.out.println("Type 'quit' to exit the game.");

        boolean running = true;

        while (running) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("quit")) {
                running = false;
                System.out.println("Game ended.");
            } else {
                Command command = parser.parseCommand(input);
                processCommand(command);

                if (command == null) {
                    System.out.println("Unknown command.");
                }

                if (gameState.isGameWon()) {
                    running = false;
                    System.out.println("Victory.");
                }
            }
        }

        scanner.close();
    }

    public void processCommand(Command command) {
        if (command != null) {
            command.execute();
        }
    }
}