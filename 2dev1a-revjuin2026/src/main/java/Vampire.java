public class Vampire extends Character {

    public Vampire(int life, String name) {
        super(life, name);// super pour appeler le constructeur du parent
    }

    @Override
    public boolean attack(Character ennemy) {
        if (Math.random() < 0.4) {
            return false;
        }

        int damage = ennemy.getLife() / 10;
        ennemy.hurt(damage);
        return true;
    }
}
