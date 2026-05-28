public class Warrior extends Character {
    private Weapon weapon;
    public Warrior(int life, String name, Weapon weapon) {
        super(life,  name);
        this.weapon = weapon;

    }

    public Weapon getWeapon() {
        return weapon;
    }

    @Override
    public boolean attack(Character ennemy) {
        if (Math.random() > this.weapon.getProbality()) {
            return false;
        }

        ennemy.hurt(this.weapon.getDamage());
        return true;
    }
}
