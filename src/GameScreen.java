public class GameScreen implements Screen, HealthObserver {
    private InputHandler input;
    private boolean is_running;
    private Player player;
    private Game game;

    public GameScreen(Game game) {
        this.game = game;
        input = new InputHandler(); // create a new objcet from input handler
        this.player = new Player();
        this.is_running = true;
        player.addHealthObserver(this); //// Register GameScreen class as a health observer in the list that want to be
                                        /// updated when change is happening

    }

    // This method will automatically be called whenever player health changes
    @Override
    public void healthUpdate(int playerNewHealth) {
        System.out.println("Player Health Updated: " + playerNewHealth);
    }

    // screen of the game and its logic
    @Override
    public void show_screen() {
        /// game screen is developng to show the user choose to what to do
        // notify user that game staty and give some info about game
        String[] gameDescription = { "New Game Started!", "You wake up stranded on an island....",
                "Goal: Collect 3 Wood, 2 Rope, 2 Metal to craft a boat and escape!",
                "The island is dangerous. You may need a weapon to survive." };
        BoxDrawing.printBox2(gameDescription);
        // needs development
        // apply the notifyobserver method to notify the health here

        while (player.is_Alive() && is_running) {
            // Show current health at the start of each loop
            System.out.println("Current Health: " + player.get_health());
            game_Main_Menu();
            System.out.print("Choose option: ");
            /// here we use inptHandler cllass to hadnel the input
            int choice = input.getInt();
            choice_handler_game_menu(choice);
        }
        if (!player.is_Alive()) {
            System.out.println("You died!");
        }
        System.out.println("Returning to Main Menu...");
        // need to change the screen to the main menu.
    }

    // game menu that user can play the game
    private void game_Main_Menu() {
        String[] game_menu = { "1. Explore", "2. Rest", "3. View Inventory", "4. Craft Boat",
                "5. Return to Main Menu" };
        BoxDrawing.printBox(game_menu);
    }

    /// choice handler to handle when user choose an option
    private void choice_handler_game_menu(int choice) {
        switch (choice) {
            case 1 -> explore();
            case 2 -> recover();
            case 3 -> player.get_Inventory().display_inventory();
            case 4 -> craft_boat();
            case 5 -> is_running = false;
            default -> System.out.println("Invalid choice.");
        }
        System.out.println();
    }

    private void explore() {

        Location location = LocationFactory.getRandomLocation();
        System.out.println("\nYou travel to the " + location.get_location_name() + "...");

        // 50% chance to encounter enemy
        if (Math.random() < 0.6) {
            Enemy enemy = EnemyFactory.createEnemy(location.get_location_name());
            // Attempt to create an enemy for this location
            // Shipwreck (and other locations without enemies) returns null
            // ✅ Check for null before accessing enemy properties to avoid
            // NullPointerException
            // check for null to prevent crash
            if (enemy != null) {
                System.out.println("An enemy appears! It's a " + enemy.getEnemyName() +
                        " (Level " + enemy.getEnemyLevel() + ")");
                // combat system
                CombatingSystem.fight(player, enemy);
                if (!player.is_Alive())
                    return;
            } else {
                System.out.println("No enemies appear here.");
            }

        } else {
            System.out.println("No enemies appear here.");
        }

        // Location-specific puzzle / reward
        location.search_into_location(player);
    }

    /// handel when player wants to rest the in game
    private void recover() {
        player.recover(10);
        System.out.println("You rest and recover 10 health.");
    }

    /// handel when player wants to make a boat in the game
    private void craft_boat() {

        if (player.get_Inventory().canCraftBoat()) {
            player.get_Inventory().craftBoat();

            System.out.println("You sail away and escape the island!");
            System.out.println("YOU WIN!");

            is_running = false;
        } else {
            System.out.println("You do not have enough materials.");
            System.out.println("Required: 3 Wood, 2 Rope, 2 Metal.");
        }
    }

}
