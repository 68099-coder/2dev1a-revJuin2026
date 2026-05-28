public enum Weapon {
    SWORD(6,0.5),
    AXE(5,0.6),
    BOW(8,0.4);

    private final int damage;
    private final double probality;

    Weapon(int damage, double probality) {
        this.damage = damage;
        this.probality = probality;
    }

    public int getDamage() {
        return damage;
    }

    public double getProbality() {
        return probality;
    }
}
