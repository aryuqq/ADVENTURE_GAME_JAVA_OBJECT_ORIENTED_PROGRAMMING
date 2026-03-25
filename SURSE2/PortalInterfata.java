package CLASE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class PortalInterfata {

    JFrame frame;
    JPanel panel_portal;
    JPanel panel;
    JPanel panel_button;
    JButton button;
    Random rand = new Random();

    public void create(Character selectedCharacter , Account account){
        frame = new JFrame("Sanctoar");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.setBackground(Color.BLACK);
        panel_portal = new JPanel();
        panel_portal.setBackground(Color.BLACK);
        frame.add(panel_portal);
        panel = new JPanel();
        panel.setBorder(BorderFactory.createBevelBorder(1));
        JLabel label_sanctoar = new JLabel("Portal");
        label_sanctoar.setFont(new Font("Algerian", Font.BOLD, 30));
        label_sanctoar.setBounds(350 , 100 , 100 , 100);
        label_sanctoar.setForeground(Color.BLACK);
        label_sanctoar.setBackground(Color.BLACK);
        panel.add(label_sanctoar);
        ImageIcon gifportal = new ImageIcon("src/CLASE/Portal Pixel Art GIF – Portal Pixel Art Pixelized – Ищите GIF-файлы и обменивайтесь ими.gif");
        JLabel label = new JLabel(gifportal);
        label.setBounds(0 , 100 , 500 , 500);
        panel_portal.add(label);
        frame.add(panel_portal , BorderLayout.CENTER);
        frame.add(panel , BorderLayout.NORTH);
        frame.setVisible(true);
        button = new JButton("NEXT LVL");
        button.setFont(new Font("Algerian", Font.BOLD, 20));
        button.setBackground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY);
        panel_button = new JPanel();
        panel_button.add(button);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                selectedCharacter.addExperience(selectedCharacter.level * 5);
                JOptionPane.showMessageDialog(frame, "Felicitari ai trecut la urmatorul nivel.Ai castigat " + selectedCharacter.level * 5 + " xp");
                if(selectedCharacter.ability_list.size() > 0) {
                    for (int i = 0; i < selectedCharacter.ability_list.size(); i++) {
                        selectedCharacter.ability_list.remove(i);
                    }
                }
                if(selectedCharacter.ability_list.size() < 2){
                    selectedCharacter.ability_list.add(new Ice(rand.nextInt(30 , 55), rand.nextInt(20 , 50) ));
                    selectedCharacter.ability_list.add(new Fire(rand.nextInt(30 , 55), rand.nextInt(20 , 50) ));
                    selectedCharacter.ability_list.add(new Earth(rand.nextInt(30 , 55), rand.nextInt(20 , 50) ));
                }

                GameInterfata game = new GameInterfata();
                game.create(selectedCharacter , account);
                frame.dispose();

            }
        });
        frame.add(panel_button , BorderLayout.SOUTH);

    }

}
