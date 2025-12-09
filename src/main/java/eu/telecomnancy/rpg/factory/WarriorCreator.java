package eu.telecomnancy.rpg.factory;

import eu.telecomnancy.rpg.Warrior;

public class WarriorCreator extends CharacterCreator{

    @Override
    public Warrior createCharacter(String Name) {
        return new Warrior(Name);
    }

}
