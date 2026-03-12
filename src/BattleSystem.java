public class BattleSystem {
    public void startBattle(Player player1, Player player2) {
        System.out.println("Battle starts!");
        int round = 1;

        while (player1.getCharacter().isAlive() && player2.getCharacter().isAlive()) {
            System.out.println();
            System.out.println("Round " + round);
            performAttack(player1, player2);
            if (!player2.getCharacter().isAlive()) {
                break;
            }
            performAttack(player2, player1);

            player1.getCharacter().recoverStamina();
            player2.getCharacter().recoverStamina();
            round++;
        }

        Player winner = player1.getCharacter().isAlive() ? player1 : player2;
        System.out.println();
        System.out.println(winner.getName() + " wins!");
    }

    private void performAttack(Player attacker, Player defender) {
        Character atk = attacker.getCharacter();
        Character def = defender.getCharacter();

        int rawDamage = atk.rollDamage();
        int dealt = def.takeDamage(rawDamage);

        System.out.println(attacker.getName() + " (" + atk.getName() + ") attacks "
                + defender.getName() + " (" + def.getName() + ") for " + dealt + " damage.");
        System.out.println(def.getName() + " health: " + def.getHealth());
    }
}
