package gui;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import player.Character;
import player.Monster;
import javax.swing.JTextField;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class BattlePanel extends JPanel {
	private JTextArea actionLog, battleLog;
	private JButton basicAttackButton, skillAttackButton, ultimateButton, negotiateButton, nextButton;
	private JScrollPane scrollPane;
	private JPanel southPanel, northPanel, centerPanel;
	private JLabel playerHpLabel, monsterHpLabel, goldLabel, weaponLabel, monsterLabel, monsterName;
	private Monster monster;
	private Character player; // Assuming there's a Player class similar to Monster
	private ImageIcon monsterIcon;
	private JButton btnNewButton;
	private PanelSwitchListener listener;

	public BattlePanel(PanelSwitchListener listener, Character player) {
		this.player = player;
		monster = Monster.randomMonster();
		this.listener = listener;
		initUI();
		initGame();
	}

	private void initGame() {
		loadMonsterImage();
		updateGameState();
	}

	private void loadMonsterImage() {
		int newWidth = 700;
		int newHeight = 700;
		ImageIcon originalIcon = monster.getIcon();
		Image scaledImage = originalIcon.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
		monsterIcon = new ImageIcon(scaledImage);

	}

	private void initUI() {
		setLayout(new BorderLayout());
		actionLog = new JTextArea();
		actionLog.setEditable(false);
		scrollPane = new JScrollPane(actionLog);
		add(scrollPane, BorderLayout.CENTER);

		southPanel = new JPanel();
		basicAttackButton = new JButton("Basic Attack");
		skillAttackButton = new JButton("Skill Attack");
		ultimateButton = new JButton("Ultimate");
		negotiateButton = new JButton("Attempt To Negotiate (Bribe)");

		basicAttackButton.addActionListener(this::basicAttack);
		skillAttackButton.addActionListener(this::skillAttack);
		ultimateButton.addActionListener(this::ultimateAttack);
		negotiateButton.addActionListener(this::negotiate);

		southPanel.add(basicAttackButton);
		southPanel.add(skillAttackButton);
		southPanel.add(ultimateButton);
		southPanel.add(negotiateButton);
		add(southPanel, BorderLayout.SOUTH);
		
		nextButton = new JButton("Next");
		nextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Story", "");
			}
		});
		southPanel.add(nextButton);
		nextButton.setVisible(false);
		

		northPanel = new JPanel();
		playerHpLabel = new JLabel();
		playerHpLabel.setText(String.valueOf(player.getHealth()));
		goldLabel = new JLabel("Gold: 0");
		weaponLabel = new JLabel(player.getWeapon().getName());

		northPanel.add(playerHpLabel);
		northPanel.add(goldLabel);
		northPanel.add(weaponLabel);
		add(northPanel, BorderLayout.NORTH);

		int newWidth = 800; // Increase width to 500 pixels
		int newHeight = 800;
		ImageIcon originalIcon = monster.getIcon();
		Image scaledImage = originalIcon.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
		monsterIcon = new ImageIcon(scaledImage);
		centerPanel = new JPanel();
		centerPanel.setLayout(null);
		add(centerPanel, BorderLayout.CENTER);

		btnNewButton = new JButton("Menu");
		btnNewButton.setBounds(1338, 0, 78, 34);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Menu", "");
			}
		});
		centerPanel.add(btnNewButton);

		monsterLabel = new JLabel(monsterIcon);
		monsterLabel.setBounds(269, 64, 700, 700);
		centerPanel.add(monsterLabel);

		monsterHpLabel = new JLabel(Integer.toString(monster.getHealth()));

		monsterHpLabel.setBounds(101, 97, 61, 28);
		centerPanel.add(monsterHpLabel);
		monsterHpLabel.setText(Integer.toString(monster.getHealth()));

		battleLog = new JTextArea(); 
		battleLog.setEditable(false); 
		battleLog.setBounds(1084, 97, 333, 439);
		centerPanel.add(battleLog);
		battleLog.setColumns(10);

		JLabel lblNewLabel = new JLabel("Battle Log");
		lblNewLabel.setBounds(1214, 80, 86, 16);
		centerPanel.add(lblNewLabel);

		monsterName = new JLabel(monster.getName());
		monsterName.setBounds(101, 80, 61, 16);
		centerPanel.add(monsterName);
	}
	
	public void startBattle(Monster m) {
		monster = m;
		nextButton.setVisible(false);
		enableAttackButtons(true);
		battleLog.setText("");
		monsterHpLabel.setText(String.valueOf(monster.getMaxHP()) + " HP");
		monsterName.setText(monster.getName());
		monsterIcon = monster.getIcon();
		monsterLabel.setIcon(monsterIcon);
		
		player.setHealth(player.getMaxHP());
		playerHpLabel.setText("Health: " + String.valueOf(player.getHealth()));
		goldLabel.setText("Gold: " + String.valueOf(player.getGold()));
		weaponLabel.setText("Weapon: " + player.getWeapon().getName());
		
	}

	private void basicAttack(ActionEvent e) {
		monster.decreaseHealth(player.getDamage()); // Assume each attack reduces 10 HP
		battleLog.append("Player attacks Monster! " + "Dealt "+ player.getDamage() + " HP\n");
		monsterAttack(); // Monster retaliates
		updateGameState();
	}

	private void skillAttack(ActionEvent e) {
		monster.decreaseHealth(7); // Assume each attack reduces 7 HP
		battleLog.append("Player attacks Monster! Fireball Jiutsu! " + 7 + " HP\n");
		monsterAttack(); // Monster retaliates
		updateGameState();
	}

	private void ultimateAttack(ActionEvent e) {
		monster.decreaseHealth(12); // Assume each attack reduces 12 HP
		battleLog.append("Player attacks Monster! ICBM Launch!" + 12 + " HP\n");
		monsterAttack(); // Monster retaliates
		updateGameState();
	}

	private void negotiate(ActionEvent e) {
		if(player.getGold() > 4) {
			player.addGold(player.getGold()/2);
			battleLog.append("Player loses half their gold!\n");
		}
		else {
			player.decreaseHealth(2);
			battleLog.append("Negotiations failed! lose 2 health.\n");
		}
		if (player.getHealth() == 0) {
			playerDies();
		}
		updateGameState();
	}

	private void monsterAttack() {

		if (monster.getHealth() > 0) {
			player.decreaseHealth(monster.getDamage()); // Assume monster's attack value is dynamic
			battleLog.append(monster.getName() + " attacks Player for " + monster.getDamage() + " HP!\n");
		}
		
		if (player.getHealth() == 0) {
			playerDies();
		}
	}

	private void playerDies() {
		battleLog.setText(" ");
		battleLog.append("You died! Battle Restarts!\n");
		player.setHealth(player.getMaxHP());
		monster.setHealth(monster.getMaxHP());
	}
	private void enableAttackButtons(boolean b) {
		basicAttackButton.setEnabled(b);
		skillAttackButton.setEnabled(b);
		ultimateButton.setEnabled(b);
		negotiateButton.setEnabled(b);
	}

	private void updateGameState() {
		playerHpLabel.setText("HP: " + player.getHealth());
		monsterHpLabel.setText("HP: " + monster.getHealth());
		
		
		if(monster.getHealth() == 0) {
			battleLog.append("You have defeated " + monster.getName()+". You earned " + monster.getReward() + "gold.\n");
			player.addGold(monster.getReward());
			basicAttackButton.setEnabled(false);
			skillAttackButton.setEnabled(false);
			ultimateButton.setEnabled(false);
			negotiateButton.setEnabled(false);
			nextButton.setVisible(true);
		}
		
		goldLabel.setText("Gold: " + player.getGold());
	}
}
