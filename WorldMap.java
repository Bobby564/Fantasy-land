package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JPanel;

import edu.princeton.cs.algs4.Graph;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class WorldMap extends JPanel implements ActionListener {
	private Graph map;
	private final String[] locations = { "Forest", "Village", "Orc Lair", "Bandit Camp", "Riverbank" };
	private int playerPos;
	private PanelSwitchListener listener;
	private JPanel southPanel;
	private JButton back;
	private JButton[] buttons;

	WorldMap(PanelSwitchListener switchListener) {
		this.listener = switchListener;
		map = importMap();
		init();
		playerPos = 0;
	}

	private void init() {
		setPreferredSize(new Dimension(1600, 900));
		setLayout(new BorderLayout());
		southPanel = new JPanel();
		back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Story", "Story");
				
			}
		});
		southPanel.add(back);
		
		buttons = new JButton[locations.length];
		for(int i = 0; i < locations.length; i++) {
			JButton btn = new JButton(locations[i]);
			btn.addActionListener(this);
			btn.setBounds(50, 50, 75, 75);
			buttons[i] = btn;
			southPanel.add(btn);
		}
		add(southPanel, BorderLayout.SOUTH);
		repaint();
		setVisible(true);
	}

	public void moveLocation(String s) {
		ArrayList<Integer> locs = new ArrayList<>();
		for(int x : map.adj(playerPos)) {
			locs.add(x);
		}
		for(int v = 0; v < locations.length; v++) {
			if (locations[v] == s) {
				if (locs.contains(v)) {
					System.out.println("Moved player to " + v);
					playerPos = v;
				}
			}
		}
	}
	
	private Graph importMap() {
		Scanner scn = null;
		try {
			scn = new Scanner(new File("src/resources/map.txt"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		Graph g = new Graph(scn.nextInt());

		// Skip Edges number
		scn.next();
		while (scn.hasNextInt()) {
			g.addEdge(scn.nextInt(), scn.nextInt());
		}
		return g;
	}

	public int getPlayerPos() {
		return playerPos;
	}

	public void setPlayerPos(int i) {
		playerPos = i;
	}

	public String[] locations() {
		return locations;
	}
	public void checkLocation(int v) {
		if (playerPos == v) {
			
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		moveLocation(e.getActionCommand());
	}
}
