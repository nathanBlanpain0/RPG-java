import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.Team;
import eu.telecomnancy.rpg.factory.PriestCreator;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import eu.telecomnancy.rpg.factory.WizardCreator;
import eu.telecomnancy.rpg.strategy.AgressiveStrategy;
import eu.telecomnancy.rpg.strategy.DefensiveStrategy;
import eu.telecomnancy.rpg.strategy.NeutralStrategy;
import eu.telecomnancy.rpg.visitor.BuffVisitor;
import eu.telecomnancy.rpg.visitor.DamageVisitor;
import eu.telecomnancy.rpg.visitor.HealVisitor;
import eu.telecomnancy.rpg.visitor.StrategyVisitor;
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
    DefensiveStrategy defensiveStrategy;
    AgressiveStrategy agressiveStrategy;
    NeutralStrategy neutralStrategy;

    @BeforeEach
    void setUp() {

        warriorCreator = new WarriorCreator();
        wizardCreator = new WizardCreator();
        priestCreator = new PriestCreator();
        healVisitor = new HealVisitor();
        damageVisitor = new DamageVisitor();
        buffVisitor = new BuffVisitor();
        defensiveStrategy = new DefensiveStrategy();
        agressiveStrategy = new AgressiveStrategy();
        neutralStrategy = new NeutralStrategy();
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

        moisans.setStrategy(neutralStrategy);
        int atkNeutral = moisans.attack();
        int dgtNeutral = moisans.damage(atkNeutral);
        moisans.setStrategy(agressiveStrategy);
        int atkAgressive = moisans.attack();
        int dgtAgressive = moisans.damage(atkNeutral);
        moisans.setStrategy(defensiveStrategy);
        int atkDefensive = moisans.attack();
        int dgtDefensive = moisans.damage(atkNeutral);

        assertTrue(atkNeutral < atkAgressive);
        assertTrue(atkNeutral > atkDefensive);

        assertTrue(dgtNeutral < dgtAgressive);
        assertTrue(dgtNeutral > dgtDefensive);
    }
}