import java.util.Random;

public class LocationFactory {
    private static Random random = new Random();
    private static boolean first_Explore = true; // tracks the first exploration TO GIVE PRIORITY TO LOCATION OCCUR

    public static Location getRandomLocation() {
        if (first_Explore) {
            first_Explore = false;// mark that first explore has happened
        }
        // 50% chance to return Shipwreck on first explore
        if (Math.random() < 0.5) {
            return new ShipwreckLocation();
        }
        // // Normal random generation after first explore
        int choice = random.nextInt(4); // 0 to 3
        return switch (choice) {
            case 0 -> new ForestLocation();
            case 1 -> new CaveLocation();
            case 2 -> new BeachLocation();
            default -> new ShipwreckLocation();
        };
    }

}
