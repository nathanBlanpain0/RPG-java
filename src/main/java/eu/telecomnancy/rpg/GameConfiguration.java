package eu.telecomnancy.rpg;

public class GameConfiguration {

    private static GameConfiguration instance;
    private int level_difficulty ;
    private int team_size ;

    private GameConfiguration () {
        this.level_difficulty = 0;
        this.team_size = 0;
    }

    public static synchronized GameConfiguration getInstance() {
        if (instance == null) {
            instance = new GameConfiguration();
        }
        return instance;
    }

    public void setDifficulty(int level_difficulty){
        this.level_difficulty = level_difficulty;
    }

    public int getLevel_difficulty(){
        return this.level_difficulty;
    }

    public void setTeam_size(int team_size) {
        this.team_size = team_size;
    }

    public int getTeam_size() {
        return team_size;
    }
}
