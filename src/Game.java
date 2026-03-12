import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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

        Player player1 = new Player(p1Name, p1Character);
        Player player2 = new Player(p2Name, p2Character);

        System.out.println("PowerUps can trigger: Critical Strike, Heal, Shield.");

        BattleSystem battleSystem = new BattleSystem();
        battleSystem.startBattle(player1, player2);

        scanner.close();
    }

    private static Character chooseCharacter(Scanner scanner, int playerNumber) {
        while (true) {
            System.out.println("Player " + playerNumber + " choose character:");
            System.out.println("1 - Warrior");
            System.out.println("2 - Mage");
            System.out.println("3 - Archer");
            System.out.println("4 - Assassin");
            System.out.print("Selection: ");
            String input = scanner.nextLine().trim();

            if ("1".equals(input)) {
                return new Warrior();
            } else if ("2".equals(input)) {
                return new Mage();
            } else if ("3".equals(input)) {
                return new Archer();
            } else if ("4".equals(input)) {
                return new Assassin();
            }

            System.out.println("Invalid choice. Try again.");
        }
    }
}
