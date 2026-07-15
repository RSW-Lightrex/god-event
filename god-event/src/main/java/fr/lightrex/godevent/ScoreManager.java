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
    
    public UUID getUUIDMeilleurScore() {
        UUID meilleureUUID = null;
        int meilleurScore = 0;
        
        for (Map.Entry<UUID, Integer> entry : scores.entrySet()) {
        	if (entry.getValue() > meilleurScore) {
        		meilleurScore = entry.getValue();
        		meilleureUUID = entry.getKey();
        	}
        }
        
        return meilleureUUID;
    }; 
    
    public void resetScores() {
        scores.clear();
    }
    	
}
