
/**
 * Write a description of class InventoryCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InventoryCommand implements Command {
    private Player player;

    public InventoryCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {
        player.showInventory();
    }
}