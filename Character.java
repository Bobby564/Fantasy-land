package player;

import javax.swing.ImageIcon;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class Character {
	private String name;
	private int maxHP;
	private int health;
	private int mana;
	private Weapon weapon;
	private ImageIcon icon;
	private int gold;

	public Character(String name, int maxHP, Weapon weapon) {
		this.name = name;
		this.maxHP = maxHP;
		this.weapon = weapon;
		this.health = maxHP;
		this.gold = 0;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public int getMana() {
		return mana;
	}

	public void setMana(int mana) {
		this.mana = mana;
	}

	public String getName() {
		return name;
	}

	public void setName(String s) {
		name = s;
	}

	public int getMaxHP() {
		return maxHP;
	}

	public void setMaxHP(int hp) {
		this.maxHP = hp;
	}

	public int getDamage() {
		return weapon.getDamage();
	}

	public ImageIcon getIcon() {
		return icon;
	}

	public void setImage(ImageIcon ic) {
		icon = ic;
	}

	public void addGold(int gold) {
		this.gold += gold;
	}

	public int getGold() {
		return gold;
	}

	public Weapon getWeapon() {
		return weapon;
	}

	public void setWeapon(Weapon weapon) {
		this.weapon = weapon;
	}

	public void decreaseHealth(int damage) {
		if ((health - damage) < 0) {
			health = 0;
		} else {
			health -= damage;
		}
	}
}
