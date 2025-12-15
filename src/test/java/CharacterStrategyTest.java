import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.Team;
import eu.telecomnancy.rpg.factory.PriestCreator;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import eu.telecomnancy.rpg.factory.WizardCreator;
import eu.telecomnancy.rpg.visitor.BuffVisitor;
import eu.telecomnancy.rpg.visitor.DamageVisitor;
import eu.telecomnancy.rpg.visitor.HealVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CharacterStrategyTest {

    WarriorCreator warriorCreator;
    WizardCreator wizardCreator;
    PriestCreator priestCreator;
    HealVisitor healVisitor;
    DamageVisitor damageVisitor;
    BuffVisitor buffVisitor;
    Team team1, team2;
    GameCharacter blanpain, moisans, godard;

    @BeforeEach
    void setUp() {

        warriorCreator = new WarriorCreator();
        wizardCreator = new WizardCreator();
        priestCreator = new PriestCreator();
        healVisitor = new HealVisitor();
        damageVisitor = new DamageVisitor();
        buffVisitor = new BuffVisitor();
        blanpain = warriorCreator.createCharacter("Blanpain");
        moisans = wizardCreator.createCharacter("Moisans");
        godard = priestCreator.createCharacter("Godard");
        team1  = new Team.Builder("team1")
                .withCharacter(moisans)
                .withCharacter(godard)
                .build();
        team2 = new Team.Builder("team2")
                .withCharacter(blanpain)
                .build();
    }

    @Test
    void ApllyStrategy() {

    }
}