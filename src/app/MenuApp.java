package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;


public class MenuApp {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(()->{
			JFrame frame = new JFrame("Menu Demo");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setSize(700,450);
			frame.setLocationRelativeTo(null);
			
			//text area
			JTextArea textArea = new JTextArea();
			textArea.setFont(new Font("Times New Roman", Font.BOLD, 20));
			textArea.setLineWrap(true);
			textArea.setWrapStyleWord(true);	
			textArea.setOpaque(false);
			JScrollPane scrollPane = new JScrollPane(textArea);
			scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
			frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
			
            scrollPane.setOpaque(false);
            scrollPane.getViewport().setOpaque(false);
			
			//menu bar
			JMenuBar menuBar = new JMenuBar();
			JMenu menu = new JMenu("Menu");
			//menu items
			//option 1
			JMenuItem option1 = new JMenuItem("Show Date/Time");
			option1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent event) {
					DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyy-MM-dd HH:mm:ss");
					LocalDateTime now = LocalDateTime.now();
					String stamp = now.format(fmt);
					textArea.append("[" + stamp + "]\n");
				}
			});
			
			//option2
			JMenuItem option2 = new JMenuItem("Save to log.txt");
			option2.addActionListener(new ActionListener() {
                 public void actionPerformed(ActionEvent event) {
                     try {
                        
                         FileWriter writer = new FileWriter("log.txt", true);                         
                         writer.write(textArea.getText());                         
                         writer.close();                        
                         JOptionPane.showMessageDialog(
                             frame,
                             "Saved to log.txt successfully!",
                             "File Saved",
                             JOptionPane.INFORMATION_MESSAGE
                         );

                     } catch (IOException ex) {
                         JOptionPane.showMessageDialog(
                             frame,
                             "Error saving file: " + ex.getMessage(),
                             "Save Error",
                             JOptionPane.ERROR_MESSAGE
                         );
                     }
                 }
             });
			
			//option3
            JMenuItem option3 = new JMenuItem("Change Green Background");
            option3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                	Random rand = new Random();
                	int red = rand.nextInt(100);
                	int green = 155 + rand.nextInt(100);
                	int blue = rand.nextInt(100);
                	
                	Color randomGreen = new Color(red, green, blue);
                	
                	frame.getContentPane().setBackground(randomGreen);
                }
            });
                	
                
            
            //option4
            JMenuItem option4 = new JMenuItem("Exit");
            option4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    frame.dispose();
                }
            });
            
			menu.add(option1);
			menu.add(option2);
	        menu.add(option3);
	        menu.add(option4);
	        //add menu to frame
			menuBar.add(menu);
			frame.setJMenuBar(menuBar);
			
			//set visible
			frame.setVisible(true);
			
		});
	}
}
