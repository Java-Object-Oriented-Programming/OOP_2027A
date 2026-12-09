package Week04;

public class Engine {
    private String type;
    private int hp;

    public Engine(String type, int hp) {
        this.type = type;
        this.hp = hp;
    }

    public Engine(Engine other) {
        this.type = other.type;
        this.hp = other.hp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        if (hp < 0 || hp > 2000)
            return;
        this.hp = hp;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "type='" + type + '\'' +
                ", hp=" + hp +
                '}';
    }
}
