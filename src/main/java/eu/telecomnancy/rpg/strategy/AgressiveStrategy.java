package eu.telecomnancy.rpg.strategy;

public class AgressiveStrategy implements CharacterStrategy{
    
    float attStrat = 1.2F;
    float defStrat = 0.8F;

    @Override
    public float multAttackStrategy() {
        return attStrat;
    }

    @Override
    public float multDamageStrategy() {
        return defStrat;
    }
}
