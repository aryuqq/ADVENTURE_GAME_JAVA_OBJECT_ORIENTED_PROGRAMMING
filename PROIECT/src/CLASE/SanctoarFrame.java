package CLASE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SanctoarFrame {
    JFrame frame;
    JPanel panel_sanctoar;
    JPanel panel;
    JPanel panel_button;
    JButton button;
    public void create(JLabel label_xp, JProgressBar progressBar_HP, JProgressBar progressBar_mana , Character selectedCharacter){
        frame = new JFrame("Sanctoar");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.setBackground(Color.BLACK);
        panel_sanctoar = new JPanel();
        panel_sanctoar.setBackground(Color.BLACK);
        frame.add(panel_sanctoar);
        panel = new JPanel();
        panel.setBorder(BorderFactory.createBevelBorder(1));
        JLabel label_sanctoar = new JLabel("Sanctoar");
        label_sanctoar.setFont(new Font("Algerian", Font.BOLD, 30));
        label_sanctoar.setBounds(350 , 100 , 100 , 100);
        label_sanctoar.setForeground(Color.BLACK);
        label_sanctoar.setBackground(Color.BLACK);
        panel.add(label_sanctoar);
        ImageIcon gifhealing = new ImageIcon("src/CLASE/gifsanctoar");
        JLabel label = new JLabel(gifhealing);
        label.setBounds(0 , 100 , 500 , 500);
        panel_sanctoar.add(label);
        frame.add(panel_sanctoar , BorderLayout.CENTER);
        frame.add(panel , BorderLayout.NORTH);
        frame.setVisible(true);
        button = new JButton("Continua");
        button.setFont(new Font("Algerian", Font.BOLD, 20));
        button.setBackground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY);
        panel_button = new JPanel();
        panel_button.add(button);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                progressBar_HP.setValue(selectedCharacter.current_health);
                progressBar_mana.setValue(selectedCharacter.current_mana);
                frame.dispose();
            }
        });
        frame.add(panel_button , BorderLayout.SOUTH);
    }


}
