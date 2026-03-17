public class MainMenuScreen implements Screen {

    private InputHandler input;
    private Game game;

    public MainMenuScreen(Game game) {
        this.game = game;
        input = new InputHandler(); // create the input handler
    }

    @Override
    public void show_screen() {

        while (true) {

            System.out.println("\n===== ESCAPE THE ISLAND =====");

            String[] menu = {
                    "1. Start New Game",
                    "2. Load Game",
                    "3. Help",
                    "4. Exit"
            };

            BoxDrawing.printBox(menu);
            System.out.print("Choose option: ");

            int choice = input.getInt();

            switch (choice) {

                case 1:
                    game.change_screen(new GameScreen(game)); // this will change screen to the game screen when user
                                                              // choose 1
                    break;

                case 2:
                    System.out.println("Load game not implemented yet.");
                    break;

                case 3:
                    game.change_screen(new HelpScreen(game)); // this will change screen to the HELP screen when user
                                                              // CHOOSE 3.
                    break;
                case 4:
                    game.exit_game();
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}