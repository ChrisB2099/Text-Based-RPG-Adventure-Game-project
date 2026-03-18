
/**
 * Write a description of class DropCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DropCommand implements Command {

    private GameState gameState;
    private Player player;
    private String itemName;

    public DropCommand(GameState gameState, Player player, String itemName) {
        this.gameState = gameState;
        this.player = player;
        this.itemName = itemName;
    }

    @Override
    public void execute() {
        Item item = player.findItemByName(itemName);

        if (item == null) {
            System.out.println("You are not carrying that item.");
        } else {
            player.removeItem(item);
            gameState.getCurrentLocation().addItem(item);
            System.out.println("You drop the " + item.getName() + ".");
        }
    }
}