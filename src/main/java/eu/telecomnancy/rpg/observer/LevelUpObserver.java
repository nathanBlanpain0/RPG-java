package eu.telecomnancy.rpg.observer;

import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.Priest;
import eu.telecomnancy.rpg.Warrior;
import eu.telecomnancy.rpg.Wizard;

public class LevelUpObserver implements CharacterObserver {

    public void update(GameCharacter character){
        if (character.getExperiencePoints() > 100) {
            character.setLevel(character.getLevel() + 1);
            character.setExperiencePoints(character.getExperiencePoints() - 100);
            if (character.getClass() == Warrior.class) {
                ((Warrior) character).setStrength(((Warrior) character).getStrength() + 10);
            } else if (character.getClass() == Wizard.class) {
                ((Wizard) character).setIntelligence(((Wizard) character).getIntelligence() + 10);
            } else {
                ((Priest) character).setWisdom(((Priest) character).getWisdom() + 10);
            }
            character.setHealth(character.getMaxHealth());
        }
    }
}
