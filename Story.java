package gui;

import edu.princeton.cs.algs4.Queue;
import player.Character;

/**
 * @author Angel Ayala,Iesus Gonzalez-Flores, Dylan Seeborg and RyiSnow *
 */
public class Story {
	private Queue<String> mainQuest;
	private Character player;
	private int questStep;
	public final String[] locations = {"Forest", "Village", "Orc Lair", "Bandit Camp", "Riverbank"};

	public Story(Character c) {
		player = c;
		questStep = 0;
		mainQuest = new Queue<>();
		defaultSetup();
	}

	public void defaultSetup() {
		mainQuest.enqueue("Welcome to Fantasy Land! The people in the nearby village need to be protected!");
		mainQuest.enqueue("This world is full of danger, and it's up to you to protect them from it.");
		//Dark Forest Location #1
		mainQuest.enqueue("You awaken in the cold, dark forests of Fantasy Land. You stand up, grabbing your iron sword. You head out on the path towards the village.");
		mainQuest.enqueue("You walk lazily down the path, while a nearby goblin has your scent.");
		mainQuest.enqueue("The goblin jumps out, catching you off guard. You whip out your trusty blade and fight back.");
		//Fight #1
		mainQuest.enqueue("Fight the goblin!");
		mainQuest.enqueue("With the goblin defeated, you continue walking towards the village, much more vigilantly this time.");
		mainQuest.enqueue("An hour passes, the morning light now illuminating your path forward. You approach the small village and talk to the guard.");
		//Village Location #2
		mainQuest.enqueue("The guard looks relieved to see you. He grants you access to the village, and tells you of the peril the village and its people are in.");
		mainQuest.enqueue("You hand him your map, and he marks a location a few miles south from the village.");
		mainQuest.enqueue("This is where they are, the orcs that are preparing to invade us. They've lobbed fireballs and kidnapped some of our people.");
		//Orc Lair Location #3
		mainQuest.enqueue("Approach the Orc Lair..."); //14
		//Fight #2
		mainQuest.enqueue("The savage band of orcs grab their clubs and charge towards you. You once again unsheath your sword to fight back."); 
		mainQuest.enqueue("The orcs have been slain, return to the village.");
		//Back at village
		mainQuest.enqueue("The village was attacked while you were gone! They came from the north this time, but they definitely weren't orcs!");
		mainQuest.enqueue("Go north to investigate the mysterious attackers");
		//Bandit Camp Location #4
		//Fight #3
		mainQuest.enqueue("You discover the attackers were actually a group of local bandits.");
		mainQuest.enqueue("Fight the bandit!");
		mainQuest.enqueue("Return to the village.");
		//Back at village
		mainQuest.enqueue("When you get back to the village, you see it on fire and the townspeople fleeing");
		mainQuest.enqueue("You feel a blast of air, and a roat from above you. You turn around to find what's destroyed the village");
		//Fight #4
		mainQuest.enqueue("Save the village from the dragon.");
		mainQuest.enqueue("The dragon is dead, but the village is destroyed and uninhabitable. The village people tell you there's a larger settlement down the river.");
		mainQuest.enqueue("Go back to the river near the bandit camp");
		//Riverbank Location # 5 
		mainQuest.enqueue("Steal the bandit's boat and escape");
		//Game over?
	}
	
	public String getNextQuestStep() {
		if (!mainQuest.isEmpty()) {
			return mainQuest.peek();
		} else {
			return "Quest Empty";
		}
	}
	
	public int getQuestStep() {
		return questStep;
	}
	
	public Character getPlayer() {
		return player;
	}

	public void setPlayer(Character player) {
		this.player = player;
	}

	public String progress() {
		if (!mainQuest.isEmpty()) {
			questStep++;
			return mainQuest.dequeue();
		} else {
			return "Quest Empty";
		}

	}

	public Queue<String> getQuest() {
		return mainQuest;
	}
}
