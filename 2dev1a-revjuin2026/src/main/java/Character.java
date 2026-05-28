public class Character {
    private String name;
    private int life;

    public Character(int life, String name) {
        if(name== null || name.length() <2) {
            throw new IllegalArgumentException("Le nom doit contenir au moins 2 caractères");
        }
        if (life<=0) {
            throw new IllegalArgumentException("La vie doit être strictement positif");

        }
        this.life = life;
        this.name = name;
    }

    public int getLife() {
        return life;
    }

    public String getName() {
        return name;
    }

    // méthode cure
    public void cure(int nbLife) {
        if (nbLife <= 0) {
            throw new IllegalArgumentException("nbLife doit être strictement positif");
        }
        this.life += nbLife;
    }

    //méthode hurt
    public void hurt(int nbLife) {
        if (nbLife <= 0) {
            throw new IllegalArgumentException("nbLife doit être strictement positif");
        }

        if (nbLife <= this.life) {
            this.life -= nbLife;
        } else {
            this.life = 0;

        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return false;
        }

        if (!(o instanceof Character)) {
            return false;
        }

        Character other = (Character) o;
        return this.name.equals(other.name);
    }

    /**
     * Tende d'attaquer un ennemi.
     *
     * @param ennemy le personnage attaqué
     * @return true si l'attaque réussit, false sinon
     */
    public boolean attack(Character ennemy) {
        if (Math.random() < 0.5) {
            return false;
        }

        ennemy.hurt(1);
        return true;
    }
}






