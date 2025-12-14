package eu.telecomnancy.rpg.prototype;

import eu.telecomnancy.rpg.Team;
import eu.telecomnancy.rpg.factory.PriestCreator;
import eu.telecomnancy.rpg.factory.WarriorCreator;
import eu.telecomnancy.rpg.factory.WizardCreator;

import java.util.HashMap;

public class GestionnaireTeam {

    private static HashMap<String, Team> prototypes = new HashMap<>();

    static {
        WarriorCreator warriorcreator = new WarriorCreator();
        WizardCreator wizardcreator = new WizardCreator();
        PriestCreator priestcreator = new PriestCreator();
        warriorcreator.createCharacter("Alexis");
        wizardcreator.createCharacter("Raph'atelle");
        priestcreator.createCharacter("Nathan");
        createPrototype("balanced");
    }

    public static void createPrototype(String equipe_name) {
        Team team = new Team(equipe_name);
        // on rajoutera les personnages avec le builder.
        prototypes.put(equipe_name, team);
    }

    public static Team getPrototype(String equipe_type) {
        Team prototype = prototypes.get(equipe_type);
        if (prototype != null) {
            return prototype.cloner();
        }
        throw new IllegalArgumentException("Team préconstruite inconnue: " + equipe_type);
    }
}
