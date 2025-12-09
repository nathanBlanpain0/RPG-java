package eu.telecomnancy.rpg.factory;

import eu.telecomnancy.rpg.GameCharacter;

public abstract class CharacterCreator {
    public abstract GameCharacter createCharacter(String Name);

}
