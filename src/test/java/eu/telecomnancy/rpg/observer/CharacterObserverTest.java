package eu.telecomnancy.rpg.observer;

import eu.telecomnancy.rpg.Warrior;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CharacterObserverTest {

    DeathObserver deathObserver;
    LevelUpObserver levelUpObserver;
    GestionnaireAlert gestionnaireAlert;
    WarriorCreator warriorCreator;
    Warrior Blanpain;

    @BeforeEach
    void setUp() {
        warriorCreator = new WarriorCreator();
        gestionnaireAlert = new GestionnaireAlert();
        deathObserver = new DeathObserver();
        levelUpObserver = new LevelUpObserver();
        Blanpain = warriorCreator.createCharacter("Blanpain");
        Blanpain.setGestionnaireAlert(gestionnaireAlert);
        Blanpain.getGestionnaireAlert().addObserver(deathObserver, "life");
        Blanpain.getGestionnaireAlert().addObserver(levelUpObserver, "exp");
    }

    @Test
    void update() {
        Blanpain.setExperiencePoints(125);
        assertEquals(2, Blanpain.getLevel());
        assertEquals(25, Blanpain.getExperiencePoints());
        Blanpain.getGestionnaireAlert().deleteObserver(levelUpObserver);
        Blanpain.setExperiencePoints(125);
        assertEquals(125, Blanpain.getExperiencePoints());
        assertEquals(2, Blanpain.getLevel());
    }
}