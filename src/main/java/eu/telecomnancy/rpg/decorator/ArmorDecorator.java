package eu.telecomnancy.rpg.decorator;

import eu.telecomnancy.rpg.GameCharacter;

// Décorateur concret qui ajoute un bonus de défense (ex. : +10).
public class ArmorDecorator extends CharacterDecorator {

    private final int defenseBonus;

    public ArmorDecorator(GameCharacter wrappedCharacter, int defenseBonus) {
        super(wrappedCharacter);
        this.defenseBonus = defenseBonus;
    }

    public ArmorDecorator(CharacterDecorator wrappedCharacter, int defenseBonus) {
        super(wrappedCharacter);
        this.defenseBonus = defenseBonus;
    }

    @Override
    public int defense() {
        // Ajoute le bonus à la défense du personnage wrapé
        return super.defense() + defenseBonus;
    }


    // Les autres méthodes sont déléguées sans changement
}
