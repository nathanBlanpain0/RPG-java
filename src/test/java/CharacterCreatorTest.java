import eu.telecomnancy.rpg.Priest;
import eu.telecomnancy.rpg.Warrior;
import eu.telecomnancy.rpg.Wizard;
import eu.telecomnancy.rpg.factory.PriestCreator;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import eu.telecomnancy.rpg.factory.WizardCreator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;



class CharacterCreatorTest {
    private Warrior Alexis;
    private Wizard Raph;
    private Priest Nathan;

    @BeforeEach
    void setUp() {
        WarriorCreator warriorCreator = new WarriorCreator();
        WizardCreator wizardCreator = new WizardCreator();
        PriestCreator priestCreator = new PriestCreator();
        Alexis = warriorCreator.createCharacter("Alexis");
        Raph = wizardCreator.createCharacter("Raph'atelle");
        Nathan = priestCreator.createCharacter("Nathan");
    }

    @Test
    void createCharacter() {
        assertEquals("Alexis", Alexis.getName());
        assertEquals("Raph'atelle", Raph.getName());
        assertEquals("Nathan", Nathan.getName());
    }
}