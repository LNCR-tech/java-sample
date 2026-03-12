public abstract class Character {
    protected String name;
    protected int health;
    protected int attack;
    protected int defense;

    public Character(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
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
        return attack;
    }

    public int takeDamage(int rawDamage) {
        int reduced = Math.max(0, rawDamage - defense);
        health = Math.max(0, health - reduced);
        return reduced;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
