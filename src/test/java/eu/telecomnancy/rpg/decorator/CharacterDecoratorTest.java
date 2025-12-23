package eu.telecomnancy.rpg.decorator;

import eu.telecomnancy.rpg.Warrior;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import eu.telecomnancy.rpg.strategy.NeutralStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CharacterDecoratorTest {

    WarriorCreator  warriorCreator;
    Warrior blanpain;
    InvincibleDecorator blanpainInvincible, blanpainArmorInvincible;
    ArmorDecorator  blanpainArmor;
    NeutralStrategy neutralStrategy;

    @BeforeEach
    void setUp() {
        warriorCreator = new WarriorCreator();
        blanpain = warriorCreator.createCharacter("Blanpain");
        neutralStrategy = new NeutralStrategy();
        blanpain.setStrategy(neutralStrategy);
        blanpainArmor = new ArmorDecorator(blanpain, 10);
        blanpainInvincible = new InvincibleDecorator(blanpain, 1000);
        blanpainArmorInvincible = new InvincibleDecorator(blanpainArmor, 1);
    }

    @Test
    void defense() {
        assertTrue(blanpainArmor.defense() > blanpain.defense());
    }

    @Test
    void applyDamage() {
        blanpainInvincible.applyDamage(1000);
        assertEquals(1, blanpain.getHealth());
        blanpain.setHealth(blanpain.getMaxHealth());
        blanpainArmorInvincible.applyDamage(1000);
        assertEquals(1, blanpain.getHealth());
    }

    @Test
    void unwrap() {
        assertEquals(blanpain, blanpainInvincible.unwrap());
        assertEquals(blanpainArmor, blanpainArmorInvincible.unwrap());
        assertEquals(blanpain, blanpainArmor.unwrap());
        assertEquals(blanpain, ((CharacterDecorator) blanpainArmorInvincible.unwrap()).unwrap());
    }
}