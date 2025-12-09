package eu.telecomnancy.rpg.factory;

import eu.telecomnancy.rpg.Priest;

public class PriestCreator extends CharacterCreator{

    @Override
    public Priest createCharacter(String Name) {
        return new Priest(Name);
    }

}
