package journalapp;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class PersonalJournalLogger extends JFrame {
	
	private JTextArea textArea;
	private JPanel mainPanel;
	private Random rand = new Random();
	
	public PersonalJournalLogger() {
		setTitle("Personal Journal Logger");
		setSize(600, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		add(mainPanel);
		
		textArea = new JTextArea();
		textArea.setLineWrap(true);
		textArea.setWrapStyleWord(true);
		mainPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);
		
		JMenuBar menuBar = new JMenuBar();
		JMenu menu = new JMenu("Journal");
		
		JMenuItem item1 = new JMenuItem("Insert Timestamp");
		JMenuItem item2 = new JMenuItem("Save Entry to Journal File");
		JMenuItem item3 = new JMenuItem("Set Mood Color (Green Hue)");
		JMenuItem item4 = new JMenuItem("Exit Journal");
		
		menu.add(item1);
		menu.add(item2);
		menu.add(item3);
		menu.addSeparator();
		menu.add(item4);
		
		menuBar.add(menu);
		setJMenuBar(menuBar);
		
		item1.addActionListener(e -> {
			String now = LocalDateTime.now()
					.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
			textArea.setText("Entry started: " + now + "\n\n" + textArea.getText());
		});
		
		item2.addActionListener(e -> {
			try (FileWriter writer = new FileWriter("log.txt", true)) {
				writer.write(textArea.getText());
				writer.write("\n------------------------------\n");
				JOptionPane.showMessageDialog(this,  "Journal entry saved to log.txt");
			} catch (IOException ex) {
				JOptionPane.showMessageDialog(this,  "Error saving journal entry.");
			}
		});
		
		item3.addActionListener(e -> {
			int green = 150 + rand.nextInt(106);
			int red = rand.nextInt(80);
			int blue = rand.nextInt(80);
			
			Color moodGreen = new Color (red, green, blue);
			textArea.setBackground(moodGreen);
			
			String hex = String.format("#%02X%02X%02X", red, green, blue);
			item3.setText("Set Mood Color (" + hex + ")");
		});
		
		item4.addActionListener(e -> System.exit(0));
	}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			PersonalJournalLogger app = new PersonalJournalLogger();
			app.setVisible(true);
		});
	}
}
