
/**
 * Write a description of class CommandParser here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.List;

public class CommandParser {
    private GameState gameState;
    private Player player;

    public CommandParser(GameState gameState, Player player) {
        this.gameState = gameState;
        this.player = player;
    }

    public Command parseCommand(String input) {
        if (input == null) {
            return null;
        }

        input = input.trim().toLowerCase();

        if (input.equals("look")) {
            return new LookCommand(gameState);
        }

        if (input.equals("help")) {
            return new HelpCommand();
        }

        if (input.equals("inventory")) {
            return new InventoryCommand(player);
        }

        if (input.equals("talk")) {
            return new TalkCommand(gameState);
        }

        if (input.startsWith("move ")) {
            String direction = input.substring(5).trim();
            return new MoveCommand(gameState, player, direction);
        }

        if (input.startsWith("take ")) {
            String itemName = input.substring(5).trim();
            return new TakeCommand(gameState, player, itemName);
        }

        if (input.startsWith("drop ")) {
            String itemName = input.substring(5).trim();
            return new DropCommand(gameState, player, itemName);
        }

        return null;
    }
}