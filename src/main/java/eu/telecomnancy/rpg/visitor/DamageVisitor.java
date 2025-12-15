package eu.telecomnancy.rpg.visitor;

import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.Team;

public class DamageVisitor implements TeamVisitor {

    @Override
    public void VisitTeam(Team team, int value, GameCharacter... cibles) {
        for (GameCharacter cible : cibles)
            if (!team.getPlayer(cible.getName()).isDead())
                cible.applyDamage(cible.damage(value - cible.defense()));
            // else {
            // message sarcastique
            // }
    }
}
