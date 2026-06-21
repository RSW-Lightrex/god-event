package fr.lightrex.godevent;

import org.bukkit.plugin.java.JavaPlugin;

public class GodEventPlugin extends JavaPlugin {


	private ScoreManager scoreManager;
	
    @Override
    public void onEnable() {
        getLogger().info("Le plugin est activé" + getName());
        
       
        scoreManager = new ScoreManager();
        
        // TODO 3 : enregistre ton MiningListener auprès du serveur.
        // Indice : getServer().getPluginManager() te donne accès à une méthode
        // registerEvents(Listener listener, Plugin plugin)
        // Il te faut créer un "new MiningListener(...)" en lui passant ton scoreManager,
        // et passer "this" comme second argument (this = "ce plugin")
        getServer().getPluginManager().registerEvents(new MiningListener(scoreManager), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("Le plugin est desactivé" + getName());
    }
}