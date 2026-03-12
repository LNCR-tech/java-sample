public class Player {
    private final int number;
    private final String name;
    private final Character character;

    public Player(int number, String name, Character character) {
        this.number = number;
        this.name = name;
        this.character = character;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public Character getCharacter() {
        return character;
    }
}
