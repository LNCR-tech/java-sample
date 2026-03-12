public abstract class Character {
    protected String name;
    protected int health;
    protected int attack;
    protected int defense;
    protected int maxHealth;
    protected int shield;
    protected boolean criticalReady;

    public enum PowerUp {
        CRITICAL_STRIKE,
        HEAL,
        SHIELD
    }

    public Character(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        this.maxHealth = health;
        this.shield = 0;
        this.criticalReady = false;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttack() {
        return attack;
    }

    public int rollDamage() {
        int damage = attack;
        if (criticalReady) {
            damage *= 2;
            criticalReady = false;
        }
        return damage;
    }

    public int applyPowerUp(PowerUp powerUp) {
        switch (powerUp) {
            case CRITICAL_STRIKE:
                criticalReady = true;
                return 0;
            case HEAL:
                int healAmount = Math.min(20, maxHealth - health);
                health += healAmount;
                return healAmount;
            case SHIELD:
                int shieldPoints = 15;
                shield += shieldPoints;
                return shieldPoints;
            default:
                return 0;
        }
    }

    public int takeDamage(int rawDamage) {
        int remaining = rawDamage;
        if (shield > 0) {
            int absorbed = Math.min(shield, remaining);
            shield -= absorbed;
            remaining -= absorbed;
        }
        int reduced = Math.max(0, remaining - defense);
        health = Math.max(0, health - reduced);
        return reduced;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
