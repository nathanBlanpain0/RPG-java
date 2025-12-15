import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.Priest;
import eu.telecomnancy.rpg.Team;
import eu.telecomnancy.rpg.Warrior;
import eu.telecomnancy.rpg.factory.PriestCreator;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import eu.telecomnancy.rpg.factory.WizardCreator;
import eu.telecomnancy.rpg.visitor.BuffVisitor;
import eu.telecomnancy.rpg.visitor.DamageVisitor;
import eu.telecomnancy.rpg.visitor.HealVisitor;
import eu.telecomnancy.rpg.visitor.TeamVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeamVisitorTest {

    Team team1, team2;
    BuffVisitor buffVisitor;
    HealVisitor healVisitor;
    DamageVisitor damageVisitor;
    GameCharacter blanpain, moisans, godard;
    WarriorCreator warriorCreator;
    WizardCreator wizardCreator;
    PriestCreator priestCreator;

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
    void visitTeam() {
        int damage = blanpain.attack();
        int buff = 15;


        int HpBeforeDamageM = moisans.getHealth();

        team1.accept(damageVisitor, damage, moisans);
        assertTrue(HpBeforeDamageM > moisans.getHealth());

        int heal = ((Priest) godard).heal(moisans);
        int HpAfterDamageM = moisans.getHealth();

        team1.accept(healVisitor, heal, moisans);
        assertTrue(HpAfterDamageM < moisans.getHealth());

        int expectedStrengh = ((Warrior) blanpain).getStrength() + buff;

        team2.accept(buffVisitor, buff, blanpain);
        assertEquals(expectedStrengh, ((Warrior) blanpain).getStrength());

        int hpBeforeDamageG = godard.getHealth();
        HpBeforeDamageM = moisans.getHealth();

        team1.accept(damageVisitor, damage, moisans, godard);
        assertTrue(HpBeforeDamageM > moisans.getHealth());
        assertTrue(hpBeforeDamageG > godard.getHealth());

        team1.accept(damageVisitor, moisans.getHealth(), moisans);
        assertTrue(moisans.isDead());
        team1.accept(healVisitor, moisans.getHealth(), moisans);
        assertTrue(moisans.isDead());
    }
}