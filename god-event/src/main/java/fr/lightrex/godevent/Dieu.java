package fr.lightrex.godevent;

import org.bukkit.entity.Player;

public interface Dieu {

	void appliquerPouvoirs(Player player);

	void retirerPouvoirs(Player player);
	
	String getNom();
}