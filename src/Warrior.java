public class Warrior {
    private final String name;
    private int hp;
    private int power;

    public Warrior(String name, int hp, int power) {
        this.name = name;
        this.hp = hp;
        this.power = power;
    }

    public void train() {
        this.power *= 2;
    }

    public int getPower() {
        return this.power;
    }

    public String getName() {
        return name;
    }

    public void damage(int d) {
        this.hp = Math.max(this.hp - d, 0);
    }

    public boolean isAlive() {
        return this.hp > 0;
    }

    public String getInfo() {
        return "Игрок: %-8s, hp: %-3d, power: %-3d".formatted(this.name, this.hp, this.power);
    }
}
