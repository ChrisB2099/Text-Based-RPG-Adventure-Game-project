
/**
 * Write a description of class TalkCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TalkCommand implements Command {
    private GameState gameState;

    public TalkCommand(GameState gameState) {
        this.gameState = gameState;
    }

    @Override
    public void execute() {
        Location currentLocation = gameState.getCurrentLocation();
        NPC npc = currentLocation.getNPC();

        if (npc == null) {
            System.out.println("There is no one here to speak to.");
        } else {
            System.out.println(npc.getName() + " says:");
            System.out.println("\"" + npc.getDialogue() + "\"");
        }
    }
}