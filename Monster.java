package player;

import javax.swing.ImageIcon;

import edu.princeton.cs.algs4.StdRandom;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class Monster extends Character {
	private static final int reward = 5;
	public  static Monster goblin = new Monster("Goblin", StdRandom.uniform(20, 40), Weapon.goblinDagger, new ImageIcon(Monster.class.getResource("/resources/goblin_attack.jpg")));
	public  static Monster orc = new Monster("Orc", StdRandom.uniform(25, 30), Weapon.orcAxe, new ImageIcon(Monster.class.getResource("/resources/orc.jpeg")));
	public  static Monster bandit = new Monster("Bandit", StdRandom.uniform(27, 35), Weapon.banditSword, new ImageIcon(Monster.class.getResource("/resources/bandit_2.jpeg")));
	public  static Monster dragon = new Monster("Dragon", StdRandom.uniform(30, 35), Weapon.fireball, new ImageIcon(Monster.class.getResource("/resources/dragon.jpeg")));
	public  static  final Monster[] monsters = {goblin, orc, bandit, dragon};

	public Monster(String name, int maxHP, Weapon weapon, ImageIcon icon) {
		super(name, maxHP, weapon);
		this.setImage(icon);
	}

	public static Monster randomMonster() {
		return monsters[StdRandom.uniform(0, monsters.length)];
	}
	public int getReward() {
		return reward;
	}
}