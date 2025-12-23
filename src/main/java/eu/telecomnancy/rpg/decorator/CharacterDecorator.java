package eu.telecomnancy.rpg.decorator;

import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.observer.GestionnaireAlert;
import eu.telecomnancy.rpg.strategy.CharacterStrategy;

// Classe abstraite de base pour les décorateurs.
// Elle étend GameCharacter et wrap un GameCharacter pour déléguer les méthodes.
public abstract class CharacterDecorator extends GameCharacter {

    protected GameCharacter wrappedCharacter;

// ... existing code ...

    public CharacterDecorator(GameCharacter wrappedCharacter) {
        super(wrappedCharacter.getName()); // Appelle le constructeur de GameCharacter avec le nom
        this.wrappedCharacter = wrappedCharacter;
        // Plus besoin de copier l'état ici ; on délègue via getters/setters ci-dessous
    }

    // Délégation des getters/setters pour l'état partagé
    @Override
    public int getHealth() {
        return wrappedCharacter.getHealth();
    }

    @Override
    public void setHealth(int health) {
        wrappedCharacter.setHealth(health);
    }

    @Override
    public int getExperiencePoints() {
        return wrappedCharacter.getExperiencePoints();
    }

    @Override
    public void setExperiencePoints(int experiencePoints) {
        wrappedCharacter.setExperiencePoints(experiencePoints);
    }

    @Override
    public int getLevel() {
        return wrappedCharacter.getLevel();
    }

    @Override
    public void setLevel(int level) {
        wrappedCharacter.setLevel(level);
    }

    // Les autres délégations existantes restent (attack, defense, etc.)
    
    @Override
    public int attack() {
        return wrappedCharacter.attack();
    }

    @Override
    public int defense() {
        return wrappedCharacter.defense();
    }

    @Override
    public int damage(int damage) {
        return wrappedCharacter.damage(damage);
    }

    @Override
    public void applyDamage(int damage) {
        wrappedCharacter.applyDamage(damage);
    }

    @Override
    public void reset() {
        wrappedCharacter.reset();
    }

    @Override
    public boolean isDead() {
        return wrappedCharacter.isDead();
    }

    public GameCharacter unwrap() {
        return wrappedCharacter;
    }

    // Les autres méthodes de GameCharacter peuvent être déléguées de la même façon
    // (getName, getHealth, etc., mais certaines sont déjà gérées dans le constructeur)
}