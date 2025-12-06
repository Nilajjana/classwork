// Superclass
class Game {
    public void play() {
        System.out.println("Starting a generic game...");
    }
}

// Subclass for Arcade Games
class ArcadeGame extends Game {
    private String specialEffects;

    public ArcadeGame(String specialEffects) {
        this.specialEffects = specialEffects;
    }

    @Override
    public void play() {
        System.out.println("Playing an exciting arcade game!");
    }

    public void showSpecialEffects() {
        System.out.println("Special Effects: " + specialEffects);
    }
}

// Subclass for RPG Games
class RPGGame extends Game {
    private String characterName;

    public RPGGame(String characterName) {
        this.characterName = characterName;
    }

    @Override
    public void play() {
        System.out.println("Playing a role-playing game!");
    }

    public void customizeCharacter() {
        System.out.println("Customizing character: " + characterName);
    }
}

// Main Class
public class GameSystem {
    public static void main(String[] args) {
        // Array of games
        Game[] games = new Game[2];

        // Adding an ArcadeGame and an RPGGame to the array
        games[0] = new ArcadeGame("Explosive Particles");
        games[1] = new RPGGame("Knight of Valor");

        // Iterating through the games
        for (Game game : games) {
            game.play(); // Polymorphic call

            // Downcasting to access subclass-specific features
            if (game instanceof ArcadeGame) {
                ArcadeGame arcade = (ArcadeGame) game; // Downcast to ArcadeGame
                arcade.showSpecialEffects();
            } else if (game instanceof RPGGame) {
                RPGGame rpg = (RPGGame) game; // Downcast to RPGGame
                rpg.customizeCharacter();
            }

            System.out.println(); // Blank line for readability
        }
    }
}
