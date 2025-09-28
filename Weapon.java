package player;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class Weapon {
	
	public static final Weapon goblinDagger = new Weapon("Goblin Dagger", 4);
	public static final Weapon orcAxe = new Weapon("Orc Axe", 3);
	public static final Weapon fireball = new Weapon("Fireball", 10);
	public static final Weapon ironSword = new Weapon("Iron Sword", 7);
	public static final Weapon banditSword = new Weapon("Bandit Sword", 10);
	
	private int damage;
	private String name;
	
	Weapon(String name, int dmg) {
		this.name = name;
		damage = dmg;
	}
	
	public int getDamage() {
		return damage;
	}
	public String getName() {
		return name;
	}
	
}
