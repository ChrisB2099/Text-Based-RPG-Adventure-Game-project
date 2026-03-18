
/**
 * Write a description of class MoveCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MoveCommand implements Command {

    private GameState gameState;
    private Player player;
    private String direction;

    public MoveCommand(GameState gameState, Player player, String direction) {
        this.gameState = gameState;
        this.player = player;
        this.direction = direction;
    }

    @Override
    public void execute() {
        Location current = gameState.getCurrentLocation();

        // Locked reliquary door from the chapel chamber heading east
        if (direction.equalsIgnoreCase("east") && !player.hasItem("Iron Chapel Key")) {
            if (current.getExit(direction) != null) {
                System.out.println("The iron door is locked. You need the Iron Chapel Key.");
                return;
            }
        }

        Location next = current.getExit(direction);

        if (next == null) {
            System.out.println("You cannot go that way.");
        } else {
            if (direction.equalsIgnoreCase("east") && player.hasItem("Iron Chapel Key")) {
                System.out.println("You unlock the iron door with the Iron Chapel Key.");
            }

            gameState.setCurrentLocation(next);
            System.out.println("You move " + direction + ".");
            System.out.println(next.getDescription());
        }
    }
}