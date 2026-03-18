
/**
 * Write a description of class GameState here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameState {
    private Location currentLocation;
    private boolean gameWon;

    public GameState() {
        this.currentLocation = null;
        this.gameWon = false;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public void setGameWon(boolean gameWon) {
        this.gameWon = gameWon;
    }
}