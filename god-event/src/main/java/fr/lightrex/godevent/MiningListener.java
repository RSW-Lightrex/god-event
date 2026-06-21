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

    // TODO 1 : crée un constructeur qui prend un ScoreManager en paramètre
    // et l'assigne à l'attribut scoreManager.
    // Indice : public MiningListener(ScoreManager scoreManager) { ... }
    // Attention au piège classique du "this" quand le nom du paramètre
    // est identique au nom de l'attribut !


    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {

    	Player joueur = event.getPlayer();

    	UUID uuid = joueur.getUniqueId();

    	scoreManager.addScore(uuid, 3);
    }
}