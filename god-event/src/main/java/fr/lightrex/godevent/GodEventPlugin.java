package fr.lightrex.godevent;

import org.bukkit.plugin.java.JavaPlugin;

public class GodEventPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
    	getLogger().info("Le plugin est activé" + getName());
    }

    @Override
    public void onDisable() {
    	getLogger().info("Le plugin est désactivé" + getName());
    }
}