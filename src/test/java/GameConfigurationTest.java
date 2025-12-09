import eu.telecomnancy.rpg.GameConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameConfigurationTest {

    @BeforeEach
    void setUp(){
        GameConfiguration.getInstance();
    }

    @Test
    void setDifficulty() {
        GameConfiguration.getInstance().setDifficulty(1);
        assertEquals(1, GameConfiguration.getInstance().getLevel_difficulty());
    }

    @Test
    void setTeam_size() {
        GameConfiguration.getInstance().setTeam_size(3);
        assertEquals(3, GameConfiguration.getInstance().getTeam_size());

    }
}