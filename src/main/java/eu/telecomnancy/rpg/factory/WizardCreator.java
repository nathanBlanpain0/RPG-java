package eu.telecomnancy.rpg.factory;

import eu.telecomnancy.rpg.Wizard;

public class WizardCreator extends CharacterCreator{

    @Override
    public Wizard createCharacter(String Name) {
        return new Wizard(Name);
    }

}
