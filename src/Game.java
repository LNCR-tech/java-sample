import java.util.Scanner;

public class Game {
    private static final String BORDER = "====================================";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printBanner();

        System.out.print("Enter Player 1 name: ");
        String p1Name = scanner.nextLine().trim();
        if (p1Name.isEmpty()) {
            p1Name = "Player 1";
        }

        System.out.print("Enter Player 2 name: ");
        String p2Name = scanner.nextLine().trim();
        if (p2Name.isEmpty()) {
            p2Name = "Player 2";
        }

        Character p1Character = chooseCharacter(scanner, 1);
        Character p2Character = chooseCharacter(scanner, 2);

        Player player1 = new Player(1, p1Name, p1Character);
        Player player2 = new Player(2, p2Name, p2Character);

        BattleSystem battleSystem = new BattleSystem();
        battleSystem.startBattle(player1, player2);

        scanner.close();
    }

    private static void printBanner() {
        System.out.println(BORDER);
        System.out.println("        JAVA PVP ARENA - V3        ");
        System.out.println(BORDER);
    }

    private static Character chooseCharacter(Scanner scanner, int playerNumber) {
        while (true) {
            System.out.println();
            System.out.println(BORDER);
            System.out.println("Player " + playerNumber + " select a fighter:");
            System.out.println("1 - Warrior");
            System.out.println("2 - Mage");
            System.out.println(BORDER);
            System.out.print("Selection: ");
            String input = scanner.nextLine().trim();

            if ("1".equals(input)) {
                return new Warrior();
            } else if ("2".equals(input)) {
                return new Mage();
            }

            System.out.println("Invalid choice. Try again.");
        }
    }
}
