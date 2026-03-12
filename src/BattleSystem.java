public class BattleSystem {
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_CYAN = "\u001B[36m";
    private static final String ANSI_GREEN = "\u001B[32m";

    public void startBattle(Player player1, Player player2) {
        printHeader();
        int round = 1;

        while (player1.getCharacter().isAlive() && player2.getCharacter().isAlive()) {
            System.out.println();
            System.out.println("=== ROUND " + round + " ===");
            renderStatus(player1, player2);
            performAttack(player1, player2);
            if (!player2.getCharacter().isAlive()) {
                break;
            }
            performAttack(player2, player1);

            player1.getCharacter().recoverStamina();
            player2.getCharacter().recoverStamina();
            round++;
        }

        System.out.println();
        renderStatus(player1, player2);
        Player winner = player1.getCharacter().isAlive() ? player1 : player2;
        System.out.println(label(winner) + " wins!");
    }

    private void performAttack(Player attacker, Player defender) {
        Character atk = attacker.getCharacter();
        Character def = defender.getCharacter();

        int rawDamage = atk.rollDamage();
        int dealt = def.takeDamage(rawDamage);

        System.out.println(label(attacker) + " strikes " + label(defender) + " for " + dealt + " damage.");
    }

    private void printHeader() {
        System.out.println("====================================");
        System.out.println("           ASCII BATTLE UI           ");
        System.out.println("====================================");
    }

    private void renderStatus(Player player1, Player player2) {
        System.out.println(statusLine(player1));
        System.out.println(statusLine(player2));
    }

    private String statusLine(Player player) {
        Character c = player.getCharacter();
        String hpBar = bar(c.getHealth(), c.getMaxHealth(), 20);
        String stBar = bar(c.getStamina(), c.getMaxStamina(), 20);
        return label(player) + " [" + c.getName() + "] "
                + "HP " + hpBar + " " + c.getHealth() + "/" + c.getMaxHealth() + " "
                + "ST " + stBar + " " + c.getStamina() + "/" + c.getMaxStamina();
    }

    private String bar(int value, int max, int width) {
        int filled = (max == 0) ? 0 : (int) Math.round((value / (double) max) * width);
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < width; i++) {
            sb.append(i < filled ? "#" : "-");
        }
        sb.append("]");
        return sb.toString();
    }

    private String label(Player player) {
        String color = player.getNumber() == 1 ? ANSI_CYAN : ANSI_GREEN;
        return color + "P" + player.getNumber() + " " + player.getName() + ANSI_RESET;
    }
}
