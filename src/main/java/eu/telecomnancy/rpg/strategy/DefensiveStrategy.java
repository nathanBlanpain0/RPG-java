package eu.telecomnancy.rpg.strategy;

public class DefensiveStrategy implements CharacterStrategy{
    float attStrat = 0.5F;
    float defStrat = 0.5F;

    @Override
    public float multAttackStrategy() {
        return attStrat;
    }

    @Override
    public float multDamageStrategy() {
        return defStrat;
    }
}
