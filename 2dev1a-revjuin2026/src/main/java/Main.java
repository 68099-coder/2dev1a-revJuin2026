public class Main {
    static void main() {
        Warrior totor = new Warrior(30, "Totor", Weapon.SWORD);
        Vampire nosferatu = new Vampire(30,"Nosferatu");

        fight(totor, nosferatu);
    }

    public static void fight(Character perso1, Character perso2)
    {
        while (perso1.getLife() > 0 && perso2.getLife() > 0) {
            perso2.attack(perso1);
            if (perso1.getLife() == 0) {
                break;
            }

            perso1.attack(perso2);
        }

        if(perso1.getLife() > 0) {
            System.out.println(perso1.getName());
        } else {
            System.out.println(perso2.getName());

        }
    }
}
