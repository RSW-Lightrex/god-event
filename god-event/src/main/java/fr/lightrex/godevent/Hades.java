package fr.lightrex.godevent;

import org.bukkit.entity.Player;

public class Hades implements Dieu {

	@Override
	public void appliquerPouvoirs(Player player) {
    
		player.sendMessage("Pouvoir Hades debloquer : Invocation armés de squelette");
	}

	@Override
	public void retirerPouvoirs(Player player) {
		player.sendMessage("Tes pouvoirs de Hades ont été retirés");
	}

	@Override
	public String getNom() {
		return "Hades";
	}

   
}
