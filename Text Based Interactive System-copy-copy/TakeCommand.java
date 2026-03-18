
/**
 * Write a description of class TakeCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TakeCommand implements Command {

    private GameState gameState;
    private Player player;
    private String itemName;

    public TakeCommand(GameState gameState, Player player, String itemName) {
        this.gameState = gameState;
        this.player = player;
        this.itemName = itemName;
    }

    @Override
    public void execute() {
        Location currentLocation = gameState.getCurrentLocation();
        Item item = currentLocation.findItemByName(itemName);

        if (item == null) {
            System.out.println("There is no such item here.");
        } else {
            currentLocation.removeItem(item);
            player.addItem(item);
            System.out.println("You pick up the " + item.getName() + ".");

            if (item.getName().equalsIgnoreCase("Ashen Relic")) {
                gameState.setGameWon(true);
                System.out.println("As you claim the Ashen Relic, a cold silence falls over the chamber.");
                System.out.println("You have completed your quest.");
            }
        }
    }
}