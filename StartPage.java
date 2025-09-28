package gui;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import player.Character;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class StartPage extends JPanel {

	private ImageIcon image;
	private ImageIcon titleImage;
	private PanelSwitchListener listener;
	private Character player;

	public StartPage(PanelSwitchListener listener) {

		this.listener = listener;

		initialize();
	}

	private void initialize() {
		setLayout(null);
		setPreferredSize(new Dimension(1600, 900)); // Set preferred size for the panel

		titleImage = new ImageIcon(getClass().getResource("/resources/title_refined.jpeg"));
		Image originalImage = titleImage.getImage();
		int scaledWidth = 400;
		int scaledHeight = 400;
		Image scaledImage = originalImage.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
		ImageIcon scaledTitle = new ImageIcon(scaledImage);

		JButton btnNewButton = new JButton("Start");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Story", "");
			}
		});
		btnNewButton.setBounds(693, 506, 117, 48);
		add(btnNewButton);

		JLabel lblNewLabel_1 = new JLabel(scaledTitle);
		lblNewLabel_1.setSize(1000, 300);
		lblNewLabel_1.setBounds(620, 153, 266, 167);
		add(lblNewLabel_1);

		image = new ImageIcon(getClass().getResource("/resources/titlepage_prototype.jpg"));
		JLabel lblNewLabel = new JLabel(image);
		lblNewLabel.setBounds(0, -34, 1600, 900);
		add(lblNewLabel);

	}
}
