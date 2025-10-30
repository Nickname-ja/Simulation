public abstract class Predator extends Creature {
    protected float damage;

    public Predator(Coordinates coordinates, int speed, float HP, int vision, float damage) {
        super(coordinates, speed, HP, vision);
        this.damage = damage;
    }
}
