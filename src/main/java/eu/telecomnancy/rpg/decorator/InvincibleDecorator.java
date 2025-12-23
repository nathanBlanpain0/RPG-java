package eu.telecomnancy.rpg.decorator;

import eu.telecomnancy.rpg.GameCharacter;

public class InvincibleDecorator extends CharacterDecorator {

    private int nb_use;

    public InvincibleDecorator(GameCharacter wrappedCharacter, int nb_use) {
        super(wrappedCharacter);
        this.nb_use = nb_use;
    }

    public InvincibleDecorator(CharacterDecorator wrappedCharacter, int nb_use) {
        super(wrappedCharacter);
        this.nb_use = nb_use;
    }

    @Override
    public void applyDamage(int damage) {
        // prévoir une notion d'arrêt de l'invincibilité
        nb_use--;
        wrappedCharacter.setHealth(Math.max(1, this.getHealth() - damage));

    }

    @Override
    public boolean isDead() {
        return false;
    }
}