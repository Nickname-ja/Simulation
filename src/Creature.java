public abstract class Creature extends Entity {
    protected int speed;
    protected float HP;
    protected int vision;

    public Creature(Coordinates coordinates, int speed, float HP, int vision) {
        super(coordinates);
        this.speed = speed;
        this.HP = HP;
        this.vision = vision;
    }

    public int getSpeed() {
        return speed;
    }

    abstract void makeMove();
}
