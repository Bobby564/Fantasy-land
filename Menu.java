package gui;

import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
/**
 * @author Dylan Seeborg, Angel Ayala, Iesus Gonzalez-Florez
 */
public class Menu extends JPanel {
	
	private PanelSwitchListener listener;

	/**
	 * Create the panel.
	 */
	public Menu(PanelSwitchListener switchListener) {
		listener = switchListener;
		setLayout(null);
		
		JButton btnNewButton = new JButton("Resume");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Battle", "");
			}
		});
		btnNewButton.setBounds(147, 126, 149, 29);
		add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Return To Start");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Start", "");
			}
		});
		btnNewButton_1.setBounds(147, 167, 149, 29);
		add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Show Map");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listener.switchToPanel("Map", "");
			}
		});
		btnNewButton_2.setBounds(147, 207, 149, 29);
		add(btnNewButton_2);
		
	}

}
