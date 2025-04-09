public class Entity {
    private String name;
    private int health;
    private int speed;
    private int strength;

    public Entity(String name, int health, int speed, int strength) {
        this.name = name;
        this.health = health;
        this.speed = speed;
        this. strength = strength;
    }

    public Entity() {
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public double attackDamage() {
        return (double) strength / 10;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public boolean isDead() {
        return health <= 0;
    }
}
