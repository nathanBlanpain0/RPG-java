package eu.telecomnancy.rpg.strategy;

public class AgressiveStrategy implements CharacterStrategy{
    
    float attStrat = 1.5F;
    float defStrat = 1.5F;

    @Override
    public float multAttackStrategy() {
        return attStrat;
    }

    @Override
    public float multDamageStrategy() {
        return defStrat;
    }
}
