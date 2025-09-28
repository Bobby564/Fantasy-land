package gui;

import javax.swing.SwingUtilities;

import player.Character;
import player.Weapon;

/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class Game implements PanelSwitchListener{
	private Story story;
	private Character player;
	private WorldMap worldMap;

	public static void main(String[] args) {
		new Game();
	}

	public Game() {
		player = new Character("Player", 25, Weapon.ironSword);
		story = new Story(player);
		worldMap = new WorldMap(this);
		SwingUtilities.invokeLater(() -> {
			new FantasyLandGui(story, player, worldMap).setVisible(true);
		});
	}

	@Override
	public void switchToPanel(String panelName, String action) {
		
	} 

}
