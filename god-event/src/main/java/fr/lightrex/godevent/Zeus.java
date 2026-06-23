package fr.lightrex.godevent;

import org.bukkit.entity.Player;

public class Zeus implements Dieu {

	@Override
	public void appliquerPouvoirs(Player player) {
    
		player.sendMessage("Pouvoir Zeus debloquer : lancer d'eclair");
	}

	@Override
	public void retirerPouvoirs(Player player) {
		player.sendMessage("Tes pouvoirs de Zeus ont été retirés");
	}

	@Override
	public String getNom() {
		return "Zeus";
	}

   
}
