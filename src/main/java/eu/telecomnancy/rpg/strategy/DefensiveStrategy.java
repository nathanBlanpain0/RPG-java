package eu.telecomnancy.rpg.strategy;

public class DefensiveStrategy implements CharacterStrategy{
    float attStrat = 0.8F;
    float defStrat = 1.2F;

    @Override
    public float multAttackStrategy() {
        return attStrat;
    }

    @Override
    public float multDamageStrategy() {
        return defStrat;
    }
}
