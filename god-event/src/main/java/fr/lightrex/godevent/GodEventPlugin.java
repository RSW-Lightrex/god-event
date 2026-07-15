package fr.lightrex.godevent;

import org.bukkit.plugin.java.JavaPlugin;

public class GodEventPlugin extends JavaPlugin {


	private ScoreManager scoreManager;
	private EventManager eventManager;
	
    @Override
    public void onEnable() {
        getLogger().info("Le plugin est activé" + getName());
        
       
        scoreManager = new ScoreManager();
        
        getServer().getPluginManager().registerEvents(new MiningListener(scoreManager), this);
        
        getServer().getPluginManager().registerEvents(new KillListener(scoreManager), this);
        
        eventManager = new EventManager(scoreManager);
        
        eventManager.demarrerEvenement(this);
    }

    @Override
    public void onDisable() {
        getLogger().info("Le plugin est desactivé" + getName());
    }
}