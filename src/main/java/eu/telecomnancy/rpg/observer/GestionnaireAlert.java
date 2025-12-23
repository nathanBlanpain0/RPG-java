package eu.telecomnancy.rpg.observer;

import eu.telecomnancy.rpg.GameCharacter;

import java.util.HashMap;

public class GestionnaireAlert {

    private HashMap<CharacterObserver, String> observerListe = new HashMap<>();

    public void addObserver(CharacterObserver observer, String type) {
        observerListe.put(observer, type);
    }

    public void deleteObserver(CharacterObserver observer) {
        observerListe.remove(observer);
    }

    public void notifyObservers(GameCharacter character, String type) {
        for (CharacterObserver observer : observerListe.keySet()) {
            if (observerListe.get(observer).equals(type)) {
                observer.update(character);
            }
        }
    }

    public void setAlert(GameCharacter character, String type) {
        notifyObservers(character, type);
    }
}
