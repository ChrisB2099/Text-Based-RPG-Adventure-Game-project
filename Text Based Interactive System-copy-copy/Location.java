
/**
 * Write a description of class Location here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

public class Location {

    private String description;
    private Map<String, Location> exits;
    private List<Item> items;
    private NPC npc;

    public Location(String description) {
        this.description = description;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.npc = null;
    }

    public String getDescription() {
        return description;
    }

    public void setExit(String direction, Location location) {
        exits.put(direction.toLowerCase(), location);
    }

    public Location getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }

    public Set<String> getExitDirections() {
        return exits.keySet();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public Item findItemByName(String name) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void setNPC(NPC npc) {
        this.npc = npc;
    }

    public NPC getNPC() {
        return npc;
    }
}