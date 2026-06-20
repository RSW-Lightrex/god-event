package fr.lightrex.godevent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ScoreManager {
    
    private Map<UUID, Integer> scores  = new HashMap<>();
    
    public void addScore(UUID joueur, int points) {
    	int oldScore = scores.getOrDefault(joueur, 0);
    	scores.put(joueur, oldScore + points);
    	
    }

    public int getScore(UUID joueur) {
    	return scores.getOrDefault(joueur, 0);
    }
}