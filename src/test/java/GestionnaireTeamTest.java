import eu.telecomnancy.rpg.Team;
import eu.telecomnancy.rpg.prototype.GestionnaireTeam;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestionnaireTeamTest {

    Team test;

    @BeforeEach
    void setUp() {
        test = GestionnaireTeam.getPrototype("balanced");
    }

    @Test
    void getPrototype() {
        assertEquals("balanced", test.getName());
        // More test after Builder d'équipe
    }
}