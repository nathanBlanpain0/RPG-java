package eu.telecomnancy.rpg.visitor;

import eu.telecomnancy.rpg.GameCharacter;

public interface Visitable {
    void accept(TeamVisitor visitor, int value, GameCharacter... cibles);
}
