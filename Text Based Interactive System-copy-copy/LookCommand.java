
/**
 * Write a description of class LookCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LookCommand implements Command {
    private GameState gameState;

    public LookCommand(GameState gameState) {
        this.gameState = gameState;
    }

    @Override
    public void execute() {
        Location currentLocation = gameState.getCurrentLocation();

        if (currentLocation != null) {
            System.out.println(currentLocation.getDescription());
            System.out.println();

            if (!currentLocation.getExitDirections().isEmpty()) {
                System.out.println("Exits:");
                for (String direction : currentLocation.getExitDirections()) {
                    System.out.println("- " + direction);
                }
                System.out.println();
            }

            if (!currentLocation.getItems().isEmpty()) {
                System.out.println("Items here:");
                for (Item item : currentLocation.getItems()) {
                    System.out.println("- " + item.getName());
                }
                System.out.println();
            }

            if (currentLocation.getNPC() != null) {
                System.out.println("You see:");
                System.out.println("- " + currentLocation.getNPC().getName());
            }
        } else {
            System.out.println("There is no current location set.");
        }
    }
}