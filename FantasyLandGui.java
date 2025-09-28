package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;

import player.Character;
import player.Monster;;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class FantasyLandGui extends JFrame implements PanelSwitchListener {

	// Declare CardLayout and JPanel for container
	CardLayout cardLayout;
	JPanel cards, menu, mapPanel, start;
	StoryPanel storyPanel;
	Story story;
	Character player;
	WorldMap worldMap;
	BattlePanel battle;

	public FantasyLandGui (Story story, Character player, WorldMap map) {
		worldMap = map;
		this.player = player;
		this.story = story;
		setTitle("Fantasy Land");
		ImageIcon imgIcon = new ImageIcon(getClass().getResource("/resources/logo.jpg"));
		setIconImage(imgIcon.getImage());
		setSize(1600, 900);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		// Initialize CardLayout and set it to the JPanel
		cardLayout = new CardLayout();
		cards = new JPanel(cardLayout);

		// Creating individual panels
		 start = new StartPage(this);
		start.add(new JLabel("Start"));

		 battle = new BattlePanel(this, player);

		 menu = new Menu(this);
		
		 storyPanel = new StoryPanel(this, story, map);
		
		 mapPanel = new WorldMap(this);

		// Adding panels to card layout
		
		cards.add(start, "Start");
		cards.add(battle, "Battle");
		cards.add(menu, "Menu");
		cards.add(storyPanel, "Story");
		cards.add(mapPanel, "Map");

		// Adding Panels to Frame
		getContentPane().add(cards, BorderLayout.CENTER);

	}

	public static void main(String[] args) {
		
	}

	@Override
	public void switchToPanel(String panelName, String action) {
		if (action == "Goblin") {
			battle.startBattle(Monster.goblin);
		}else if(action == "Orc") {
			battle.startBattle(Monster.orc);
		}else if(action == "Map") {
			
		}else if(action == "Bandit") {
			battle.startBattle(Monster.bandit);
		}else if(action == "Dragon") {
			battle.startBattle(Monster.dragon);
		}else if (action == "Story") {
			storyPanel.checkQuestStep();
		}
	    cardLayout.show(cards, panelName);
	}
}
