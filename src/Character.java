public abstract class Character {
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int baseAttack;
    protected int armor;
    protected int stamina;
    protected int maxStamina;

    public Character(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.baseAttack = attack;
        this.armor = defense;
        this.maxStamina = 30 + (attack / 2);
        this.stamina = maxStamina;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getAttack() {
        return baseAttack;
    }

    public int getStamina() {
        return stamina;
    }

    public int getMaxStamina() {
        return maxStamina;
    }

    public int rollDamage() {
        int staminaBonus = stamina / 10;
        int damage = baseAttack + staminaBonus;
        stamina = Math.max(0, stamina - 6);
        return damage;
    }

    public void recoverStamina() {
        stamina = Math.min(maxStamina, stamina + 5);
    }

    public int takeDamage(int rawDamage) {
        int reduced = Math.max(0, rawDamage - armor);
        health = Math.max(0, health - reduced);
        return reduced;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
