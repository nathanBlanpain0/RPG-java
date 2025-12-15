package eu.telecomnancy.rpg.visitor;

import eu.telecomnancy.rpg.GameCharacter;
import eu.telecomnancy.rpg.Team;

public interface TeamVisitor {
    void VisitTeam(Team team, int value, GameCharacter... cibles);
}
