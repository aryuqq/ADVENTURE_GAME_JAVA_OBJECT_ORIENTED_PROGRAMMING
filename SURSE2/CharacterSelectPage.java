package CLASE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CharacterSelectPage {
    JFrame frame;
    Character selectedCharacter;
    Button button;

    public void create( Account account){
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.setLayout(new BorderLayout());
        frame.setBackground(Color.BLACK);

        JLabel characterText = new JLabel("Select your Character", JLabel.CENTER);
        characterText.setForeground(Color.BLACK);
        characterText.setBackground(Color.WHITE);
        characterText.setFont(new Font("Serif", Font.BOLD, 24));
        characterText.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(characterText, BorderLayout.NORTH);

        // Panou principal pentru caractere
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 2, 10, 10));
        mainPanel.setBackground(Color.BLACK);

        // Adăugăm caracterele
        for (int i = 0 ; i< account.charater_list.size(); i++) {
            mainPanel.add(createCharacterPanel( account.charater_list.get(i) , account));
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBackground(Color.BLACK);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Setăm fereastra vizibilă
        frame.setVisible(true);
    }

    private JPanel createCharacterPanel(Character character, Account account) {
        // Panou pentru fiecare caracter
        JPanel characterPanel = new JPanel();
        characterPanel.setLayout(new BorderLayout());
        characterPanel.setBackground(Color.DARK_GRAY);
        characterPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        JLabel imageLabel;
        if(character.isImmuneFire()){
            imageLabel = new JLabel(new ImageIcon("src/CLASE/newwarrior.png"));
        }else if(character.isImmuneIce()){
            imageLabel = new JLabel(new ImageIcon("src/CLASE/newMage.png"));
        }else{
            imageLabel = new JLabel(new ImageIcon("src/CLASE/newrouge.png"));
        }
        characterPanel.add(imageLabel, BorderLayout.NORTH);
        JPanel cdetailsPanel = new JPanel();
        cdetailsPanel.setLayout(new BoxLayout(cdetailsPanel, BoxLayout.Y_AXIS));
        cdetailsPanel.setBackground(Color.DARK_GRAY);
        JLabel nameLabel = new JLabel("Name: " + character.characterName);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        JLabel healthLabel = new JLabel("Health: " + character.current_health);
        healthLabel.setForeground(Color.WHITE);
        healthLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        JLabel manaLabel = new JLabel("Mana: " + character.current_mana);
        manaLabel.setForeground(Color.WHITE);
        manaLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        button = new Button("Select");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                selectedCharacter = character;
                JOptionPane.showMessageDialog(frame, "Caracterul ales : " + selectedCharacter.characterName);
                GameInterfata game = new GameInterfata();
                game.create(selectedCharacter , account);
                frame.dispose();
            }
        });
        button.setBackground(Color.DARK_GRAY);
        button.setFont(new Font("Serif", Font.PLAIN, 16));
        cdetailsPanel.add(nameLabel);
        cdetailsPanel.add(healthLabel);
        cdetailsPanel.add(manaLabel);
        cdetailsPanel.add(button);
        characterPanel.add(cdetailsPanel, BorderLayout.CENTER);
        return characterPanel;
    }



}




