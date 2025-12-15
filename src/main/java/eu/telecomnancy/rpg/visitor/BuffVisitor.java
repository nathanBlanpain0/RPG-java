package eu.telecomnancy.rpg.visitor;

import eu.telecomnancy.rpg.*;

public class BuffVisitor implements TeamVisitor {

    @Override
    public void VisitTeam(Team team, int value,  GameCharacter... cibles) {
        for (GameCharacter cible : cibles)
            if (!team.getPlayer(cible.getName()).isDead()) {
                if (cible.getClass() == Warrior.class) {
                    ((Warrior) cible).setStrength(((Warrior) cible).getStrength() + value);
                } else if (cible.getClass() == Wizard.class) {
                    ((Wizard) cible).setIntelligence(((Wizard) cible).getIntelligence() + value);
                } else {
                    ((Priest) cible).setWisdom(((Priest) cible).getWisdom() + value);
                }
            } // else {
                // message sarcastique
            // }
    }
}
