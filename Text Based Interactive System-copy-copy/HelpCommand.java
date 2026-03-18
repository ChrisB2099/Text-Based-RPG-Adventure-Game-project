
/**
 * Write a description of class HelpCommand here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class HelpCommand implements Command {

    @Override
    public void execute() {
        System.out.println("Available commands:");
        System.out.println("- look");
        System.out.println("- move <direction>");
        System.out.println("- take <item>");
        System.out.println("- drop <item>");
        System.out.println("- inventory");
        System.out.println("- talk");
        System.out.println("- help");
        System.out.println("- quit");
    }
}