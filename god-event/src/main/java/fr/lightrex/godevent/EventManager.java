package fr.lightrex.godevent;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class EventManager {

    private ScoreManager scoreManager;
    private List<Dieu> dieuxDisponibles;
    private Dieu dieuActuel;
	
    
    
    
    public EventManager(ScoreManager scoreManager) {
    	this.scoreManager = scoreManager;
    	this.dieuxDisponibles = new ArrayList<>();
    	dieuxDisponibles.add(new Zeus());
    	dieuxDisponibles.add(new Hades());
    	
    }
    
    public void terminerEvenement() {
        
    	UUID meilleureUUID = scoreManager.getUUIDMeilleurScore();
    	
    	if (meilleureUUID == null) {
    		return;
    	}
        
    	Player gagnant = Bukkit.getPlayer(meilleureUUID);
    	
        
        if (gagnant == null ) {
        	return;
        }
        
    	 int index = new Random().nextInt(dieuxDisponibles.size());

         dieuActuel = dieuxDisponibles.get(index);
         

         dieuActuel.appliquerPouvoirs(gagnant);
         
         scoreManager.resetScores();
    }
    
    public void demarrerEvenement(Plugin plugin) {
        int delaiEnTicks = 6000;
        
        Bukkit.broadcastMessage("L'evenement pour devenir un Dieux commence. Minez et tuez pour devenir le meilleur. Vous avez 5 minutes");

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
                      terminerEvenement();
                  }, delaiEnTicks);
    }

}