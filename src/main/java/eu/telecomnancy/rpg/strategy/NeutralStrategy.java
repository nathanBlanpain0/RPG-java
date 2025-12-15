package eu.telecomnancy.rpg.strategy;

public class NeutralStrategy implements CharacterStrategy {
    float attStrat = 1;
    float defStrat = 1;

    @Override
    public float multAttackStrategy() {
        return attStrat;
    }

    @Override
    public float multDamageStrategy() {
        return defStrat;
    }
}