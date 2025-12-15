package eu.telecomnancy.rpg;

import eu.telecomnancy.rpg.prototype.TeamPrototype;
import eu.telecomnancy.rpg.visitor.TeamVisitor;
import eu.telecomnancy.rpg.visitor.Visitable;

import java.util.ArrayList;
import java.util.Collection;



public class Team implements TeamPrototype, Visitable {

    private final String name;

    private Collection<GameCharacter> players;

    public Team(String name) {
        this.name = name;
        players= new ArrayList<GameCharacter>();
    }

    private Team(Builder builder) {
        this.name = builder.name;
        this.players = builder.players;
    }

    public String getName() {
        return name;
    }
    
    public Collection<GameCharacter> getPlayers() {
        return players;
    }

    public void addPlayer(GameCharacter player) {
        players.add(player);
    }

    public void removePlayer(GameCharacter player) {
        players.remove(player);
    }

    public void removePlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                players.remove(player);
                return;
            }
        }
    }

    public GameCharacter getPlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                return player;
            }
        }
        return null;
    }

    public boolean containsPlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsPlayer(GameCharacter player) {
        return players.contains(player);
    }

    @Override
    public Team cloner() {
        try {
            return (Team) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erreur de clonage de l'équipe", e);
        }
    }

    public int size() {
        return players.size();
    }
    
    /**
     * Réinitialise tous les personnages de l'équipe en appelant leur méthode reset().
     * Cela restaure notamment leurs points de vie à leur valeur maximale.
     */
    public void reset() {
        for (GameCharacter player : players) {
            player.reset();
        }
    }
    
    /**
     * Vérifie si l'équipe a au moins un personnage vivant.
     * 
     * @return true si au moins un personnage est vivant, false si tous sont morts
     */
    public boolean hasLivingCharacters() {
        for (GameCharacter player : players) {
            if (!player.isDead()) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Retourne la liste des personnages vivants de l'équipe.
     * 
     * @return une collection de personnages vivants
     */
    public Collection<GameCharacter> getLivingPlayers() {
        Collection<GameCharacter> livingPlayers = new ArrayList<>();
        for (GameCharacter player : players) {
            if (!player.isDead()) {
                livingPlayers.add(player);
            }
        }
        return livingPlayers;
    }

    public static class Builder {
        private String name;
        private Collection<GameCharacter> players;

        public Builder (String name) {
            this.name = name;
        }

        public Builder withCharacter(GameCharacter player) {
            if (players == null) {
                players = new ArrayList<>();
            }
            this.players.add(player);
            return this;
        }

        public Team build() {
            return new Team(this);
        }
    }

    public void accept(TeamVisitor visitor, int value, GameCharacter... character) {
        visitor.VisitTeam(this, value, character);
    }
}
