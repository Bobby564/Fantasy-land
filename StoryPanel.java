package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class StoryPanel extends JPanel {
	private PanelSwitchListener listener;
	private JButton btnNext, btnMap;
	private JLabel bg;
	private Story story;
	private JTextArea questText;
	private Font questFont;
	private WorldMap map;

	StoryPanel(PanelSwitchListener listener, Story story, WorldMap map) {
		this.listener = listener;
		this.story = story;
		this.map = map;
		questFont = new Font("Calibri", Font.ITALIC, 36);
		initPanel();
	}

	private void initPanel() {
		setSize(1600, 900);
		this.setLayout(new BorderLayout());

		bg = new JLabel();
		bg.setBounds(700, 0, 800, 800);
		setBackground("/resources/forest_morning.jpeg");

		add(bg, BorderLayout.CENTER);
		btnNext = new JButton("Next");
		btnMap = new JButton("Map");
		JPanel southPanel = new JPanel();
		JPanel centerPanel = new JPanel();

		btnNext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (story.getNextQuestStep() != "Quest Empty") {
					questText.setText(story.progress());
				}
				checkQuestStep();
			}
		});
		btnMap.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Map", "Map");
			}
		});
		centerPanel.setLayout(null);
		southPanel.add(btnNext);
		southPanel.add(btnMap);
		add(southPanel, BorderLayout.SOUTH);
		add(centerPanel, BorderLayout.CENTER);

		questText = new JTextArea();
		questText.setFont(questFont);
		questText.setLineWrap(true);
		questText.setWrapStyleWord(true);
		questText.setText(story.progress() + "\n\n Press Next to continue...");
		questText.setEditable(false);
		questText.setLocation(100, 200);
		questText.setSize(350, 300);
		centerPanel.add(questText);
		questText.setColumns(10);
		setVisible(true);

	}

	private void setBackground(String s) {
		ImageIcon image = new ImageIcon(getClass().getResource(s));
		Image originalImage = image.getImage();
		int scaledWidth = 800;
		int scaledHeight = 800;
		Image scaledImage = originalImage.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);
		bg.setIcon(scaledIcon);
	}

	public void checkQuestStep() {
		int step = story.getQuestStep();
		switch (step) {
		case 2:
			break;
		case 3:
			break;
		case 7:
			listener.switchToPanel("Battle", "Goblin");
			break;
		case 8:
//			btnNext.setEnabled(false); //Disable the next button until player is in correct location to continue the quest.
//			if (map.getPlayerPos() == 1) {
				setBackground("/resources/nice_village.jpeg");
//				btnNext.setEnabled(true);
//			}
			break;
		case 9:
			break;
		case 13:
			setBackground("/resources/orc_lair_2.jpeg");
			// start orc battle
			break;
		case 14:
			listener.switchToPanel("Battle", "Orc");

			break;
		case 15:
			setBackground("/resources/nice_village.jpeg");
			break;
		case 17:
			setBackground("/resources/bandit_camp.jpeg");
			break;
		case 18:

			break;
		case 19:
			listener.switchToPanel("Battle", "Bandit");
			break;
		case 20:

			setBackground("/resources/destroyed_village.jpeg");
			break;
		case 23:
			listener.switchToPanel("Battle", "Dragon");
			break;
		default:
			break;
		}
	}
}
