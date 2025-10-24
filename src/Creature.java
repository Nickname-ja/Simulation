public abstract class Creature extends Entity {
    protected int speed;
    protected int HP;

    public Creature(int x, int y, int speed, int HP) {
        super(x, y);
        this.speed = speed;
        this.HP = HP;
    }

    public int getSpeed() {
        return speed;
    }

    abstract void makeMove();
}
