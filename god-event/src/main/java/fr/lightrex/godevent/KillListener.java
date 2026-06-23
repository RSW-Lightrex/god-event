package fr.lightrex.godevent;

import java.util.UUID;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class KillListener implements Listener {

    private ScoreManager scoreManager;
    
    public KillListener(ScoreManager scoreManager) {
    	this.scoreManager = scoreManager;
    }


    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {

    	Player killer = event.getEntity().getKiller();
    	
    	if (killer == null) {
    		return;
    	}

    	UUID uuid = killer.getUniqueId();

    	scoreManager.addScore(uuid, 5);
    }
}