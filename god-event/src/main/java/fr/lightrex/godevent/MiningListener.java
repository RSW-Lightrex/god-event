package fr.lightrex.godevent;

import java.util.UUID;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class MiningListener implements Listener {

    private ScoreManager scoreManager;
    
    public MiningListener(ScoreManager scoreManager) {
    	this.scoreManager = scoreManager;
    }


    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {

    	Player joueur = event.getPlayer();

    	UUID uuid = joueur.getUniqueId();

    	scoreManager.addScore(uuid, 3);
    }
}