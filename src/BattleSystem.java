import java.util.Random;

public class BattleSystem {
    private final Random random = new Random();

    public void startBattle(Player player1, Player player2) {
        System.out.println("Battle starts!");
        System.out.println("PowerUps can trigger randomly during battle.");
        int round = 1;

        while (player1.getCharacter().isAlive() && player2.getCharacter().isAlive()) {
            System.out.println();
            System.out.println("Round " + round);
            performAttack(player1, player2);
            if (!player2.getCharacter().isAlive()) {
                break;
            }
            performAttack(player2, player1);
            round++;
        }

        Player winner = player1.getCharacter().isAlive() ? player1 : player2;
        System.out.println();
        System.out.println(winner.getName() + " wins!");
    }

    private void performAttack(Player attacker, Player defender) {
        Character atk = attacker.getCharacter();
        Character def = defender.getCharacter();

        maybeTriggerPowerUp(attacker);

        int rawDamage = atk.rollDamage();
        int dealt = def.takeDamage(rawDamage);

        System.out.println(attacker.getName() + " (" + atk.getName() + ") attacks "
                + defender.getName() + " (" + def.getName() + ") for " + dealt + " damage.");
        System.out.println(def.getName() + " health: " + def.getHealth());
    }

    private void maybeTriggerPowerUp(Player player) {
        if (random.nextInt(100) < 25) {
            Character.PowerUp powerUp = rollPowerUp();
            int effect = player.getCharacter().applyPowerUp(powerUp);
            switch (powerUp) {
                case CRITICAL_STRIKE:
                    System.out.println(player.getName() + " gains Critical Strike!");
                    break;
                case HEAL:
                    System.out.println(player.getName() + " heals for " + effect + " HP!");
                    break;
                case SHIELD:
                    System.out.println(player.getName() + " gains a Shield of " + effect + " points!");
                    break;
                default:
                    break;
            }
        }
    }

    private Character.PowerUp rollPowerUp() {
        int roll = random.nextInt(3);
        if (roll == 0) {
            return Character.PowerUp.CRITICAL_STRIKE;
        } else if (roll == 1) {
            return Character.PowerUp.HEAL;
        }
        return Character.PowerUp.SHIELD;
    }
}
