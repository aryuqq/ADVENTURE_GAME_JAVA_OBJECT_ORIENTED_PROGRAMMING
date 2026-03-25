package CLASE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class InamicFrame {
    JFrame frame;
    JPanel panelCharacter;
    JPanel panelInamic;
    JPanel panelButoane;
    Random rand = new Random();

    public void create(Character selectedCharacter , Enemy inamic , JLabel label_xp, JProgressBar progressBar_HP, JProgressBar progressBar_mana , Account account){
        frame = new JFrame("Bătălie");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 1000);
        frame.setBackground(Color.BLACK);
        frame.setLayout(new BorderLayout());


        panelCharacter = new JPanel();
        ImageIcon gifCharacter;
        if(selectedCharacter.isImmuneFire) {
            gifCharacter = new ImageIcon("src/CLASE/newwarrior.png");
        }else if(selectedCharacter.isImmuneIce){
            gifCharacter = new ImageIcon("src/CLASE/newMage.png");
        }else{
            gifCharacter = new ImageIcon("src/CLASE/newrouge.png");
        }

        panelCharacter.add(Box.createHorizontalStrut(100));
        JLabel labelC = new JLabel(gifCharacter);
        JLabel labelHealthC = new JLabel("Health: " + selectedCharacter.current_health);
        JLabel labelManaC = new JLabel("Mana: " + selectedCharacter.current_mana);
        panelCharacter.add(labelC);
        panelCharacter.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        panelCharacter.setBackground(Color.BLACK);
        JPanel statusC = new JPanel();
        statusC.setLayout(new GridLayout(2, 1));
        statusC.add(labelHealthC);
        statusC.add(labelManaC);
        statusC.setBackground(Color.BLACK);
        statusC.setForeground(Color.WHITE);

        panelCharacter.add(statusC, BorderLayout.SOUTH);





        panelInamic = new JPanel();
        panelInamic.setBackground(Color.BLACK);
        panelInamic.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        ImageIcon gifEnemy = new ImageIcon("src/CLASE/PIXELART portfolio, Javier Guerrero Diaz.gif");
        JLabel labelE = new JLabel(gifEnemy);
        panelInamic.add(labelE);
        JLabel labelHealthE = new JLabel("Health: " + inamic.current_health);
        JLabel labelManaE = new JLabel("Mana: " + inamic.current_mana);
        panelInamic.setBackground(Color.BLACK);
        JPanel statusE = new JPanel();
        statusE.setLayout(new GridLayout(2, 1));
        statusE.add(labelHealthE);
        statusE.add(labelManaE);
        statusE.setBackground(Color.BLACK);
        statusE.setForeground(Color.WHITE);

        panelInamic.add(statusE, BorderLayout.SOUTH);

        // Panel Central (pentru spațiere)
        JPanel panelCenter = new JPanel(new GridLayout(2, 1));
        panelCenter.setBackground(Color.BLACK);
        panelCenter.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        JButton attackButton = new JButton("Atack");
        JButton abilityButton = new JButton("Ability");
        attackButton.setBackground(Color.BLACK);
        attackButton.setForeground(Color.WHITE);
        attackButton.setFont(new Font("Algerian", Font.BOLD, 30));
        abilityButton.setBackground(Color.BLACK);
        abilityButton.setForeground(Color.WHITE);
        abilityButton.setFont(new Font("Algerian", Font.BOLD, 30));
        panelCenter.add(attackButton);
        panelCenter.add(abilityButton);
        JPanel textArea = new JPanel();
        textArea.setLayout(new GridLayout(0, 1, 5, 5));
        textArea.setBackground(Color.BLACK);
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Algerian", Font.BOLD, 14));
        panelCenter.add(textArea);


        // Layout pentru secțiunea de sus
        JPanel topPanel = new JPanel(new GridLayout(1, 3));
        topPanel.add(panelCharacter);
        topPanel.add(panelCenter);
        topPanel.add(panelInamic);
        topPanel.setBackground(Color.BLACK);

        frame.add(topPanel, BorderLayout.CENTER);

        attackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                int damagetoenemy = selectedCharacter.getDamage();
                inamic.reciveDamage(damagetoenemy);
                JOptionPane.showMessageDialog(frame, "You dealt " + damagetoenemy + " damage to the enemy.");
                labelHealthE.setText("Health: " + inamic.getCurrent_health());
                labelManaE.setText("Mana: " + inamic.getCurrent_mana());

                if(inamic.current_health <= 0){
                    JOptionPane.showMessageDialog(frame, "Inamicul a fost invins.Ai castigat lupta. +5xp");
                    selectedCharacter.addExperience2(5);
                    label_xp.setText("XP: " + selectedCharacter.getXp());
                    progressBar_HP.setValue(selectedCharacter.current_health);
                    progressBar_mana.setValue(selectedCharacter.current_mana);
                    frame.dispose();
                }


                if(inamic.current_health > 0){
                    boolean enemyChoise = rand.nextBoolean();
                    if(enemyChoise){
                        int ability = rand.nextInt(inamic.ability_list.size());
                        inamic.useAbility(inamic.ability_list.get(ability) , selectedCharacter);
                        if(selectedCharacter.isImmuneFire && inamic.ability_list.get(ability).getType().equals("Fire")){
                            JOptionPane.showMessageDialog(frame, "Esti imun la foc!");
                        }
                        if(selectedCharacter.isImmuneIce && inamic.ability_list.get(ability).getType().equals("Ice")){
                            JOptionPane.showMessageDialog(frame, "Esti imun la gheata!");
                        }
                        if(selectedCharacter.isImmuneEarth && inamic.ability_list.get(ability).getType().equals("Earth")){
                            JOptionPane.showMessageDialog(frame, "Esti imun la pamant!");
                        }
                    }else{
                        selectedCharacter.reciveDamage(inamic.getDamage());
                    }
                }

                if(selectedCharacter.current_health <= 0){
                    JOptionPane.showMessageDialog(frame, "Ai murit!");
                    selectedCharacter.current_health = selectedCharacter.max_health;
                    selectedCharacter.current_mana = selectedCharacter.max_mana;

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
                    CharacterSelectPage characterSelectPage = new CharacterSelectPage();
                    characterSelectPage.create(account);
                    frame.dispose();
                }

                labelHealthE.setText("Health: " + inamic.getCurrent_health());
                labelManaE.setText("Mana: " + inamic.getCurrent_mana());
                labelHealthC.setText("Health: " + selectedCharacter.getCurrent_health());
                labelManaC.setText("Mana: " + selectedCharacter.getCurrent_mana());
            }



        });

        abilityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                textArea.removeAll();
                for(int i = 0 ; i < selectedCharacter.ability_list.size() ; i++){
                    Spell ability = selectedCharacter.ability_list.get(i);
                    JButton button = new JButton("<html>" + ability.getSpellName() + "<br>Mana: " + ability.getManaCost() + "<br>Damage: " + ability.getDamage() + "</html>");
                    button.setBackground(Color.BLACK);
                    button.setForeground(Color.WHITE);
                    button.setFont(new Font("Algerian", Font.BOLD, 14));
                    button.setAlignmentX(Component.CENTER_ALIGNMENT);
                    button.setPreferredSize(new Dimension(textArea.getWidth(), 50));

                    button.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (selectedCharacter.current_mana >= ability.getManaCost()) {
                                selectedCharacter.useAbility(ability, inamic);
                                JOptionPane.showMessageDialog(frame, "Ai atacat cu abilitate");
                                if(inamic.isImmuneFire && ability.getType().equals("Fire")){
                                    JOptionPane.showMessageDialog(frame, "Inamicul este imun la foc!");
                                }
                                if(inamic.isImmuneIce && ability.getType().equals("Ice")){
                                    JOptionPane.showMessageDialog(frame, "Inamicul este imun la gheata!");
                                }
                                if(inamic.isImmuneEarth && ability.getType().equals("Earth")){
                                    JOptionPane.showMessageDialog(frame, "Inamicul este imun la pamant!");
                                }
                                selectedCharacter.ability_list.remove(ability);// Folosește abilitatea asupra inamicului
                            } else {
                                JOptionPane.showMessageDialog(frame, "Nu ai suficientă mană pentru această abilitate!");
                            }

                            // Actualizează etichetele de sănătate și mană
                            labelHealthE.setText("Health: " + inamic.getCurrent_health());
                            labelManaE.setText("Mana: " + inamic.getCurrent_mana());
                            labelHealthC.setText("Health: " + selectedCharacter.getCurrent_health());
                            labelManaC.setText("Mana: " + selectedCharacter.getCurrent_mana());

                            // Verifică dacă inamicul a fost învins
                            if (inamic.getCurrent_health() <= 0) {
                                JOptionPane.showMessageDialog(frame, "Inamicul a fost învins! Ai câștigat lupta! +5xp");
                                selectedCharacter.addExperience2(5);
                                label_xp.setText("XP: " + selectedCharacter.getXp());
                                progressBar_HP.setValue(selectedCharacter.current_health);
                                progressBar_mana.setValue(selectedCharacter.current_mana);
                                frame.dispose();
                            }

                            if(inamic.current_health > 0){
                                boolean enemyChoise = rand.nextBoolean();
                                if(enemyChoise){
                                    int ability = rand.nextInt(inamic.ability_list.size());
                                    inamic.useAbility(inamic.ability_list.get(ability) , selectedCharacter);
                                    if(selectedCharacter.isImmuneFire && inamic.ability_list.get(ability).getType().equals("Fire")){
                                        JOptionPane.showMessageDialog(frame, "Esti imun la foc!");
                                    }
                                    if(selectedCharacter.isImmuneIce && inamic.ability_list.get(ability).getType().equals("Ice")){
                                        JOptionPane.showMessageDialog(frame, "Esti imun la gheata!");
                                    }
                                    if(selectedCharacter.isImmuneEarth && inamic.ability_list.get(ability).getType().equals("Earth")){
                                        JOptionPane.showMessageDialog(frame, "Esti imun la pamant!");
                                    }

                                }else{
                                    selectedCharacter.reciveDamage(inamic.getDamage());
                                }
                            }

                            if(selectedCharacter.current_health <= 0){
                                JOptionPane.showMessageDialog(frame, "Ai murit!");
                                selectedCharacter.current_health = selectedCharacter.max_health;
                                selectedCharacter.current_mana = selectedCharacter.max_mana;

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
                                CharacterSelectPage characterSelectPage = new CharacterSelectPage();
                                characterSelectPage.create(account);
                                frame.dispose();
                            }

                            labelHealthE.setText("Health: " + inamic.getCurrent_health());
                            labelManaE.setText("Mana: " + inamic.getCurrent_mana());
                            labelHealthC.setText("Health: " + selectedCharacter.getCurrent_health());
                            labelManaC.setText("Mana: " + selectedCharacter.getCurrent_mana());

                            textArea.removeAll();
                        }

                    });

                    textArea.add(button);
                }
                textArea.revalidate();
                textArea.repaint();


                labelHealthE.setText("Health: " + inamic.getCurrent_health());
                labelManaE.setText("Mana: " + inamic.getCurrent_mana());

                if(inamic.current_health <= 0){
                    JOptionPane.showMessageDialog(frame, "Inamicul a fost invins.Ai castigat lupta +5xp");
                    selectedCharacter.addExperience2(5);
                    label_xp.setText("XP: " + selectedCharacter.getXp());
                    progressBar_HP.setValue(selectedCharacter.current_health);
                    progressBar_mana.setValue(selectedCharacter.current_mana);
                    frame.dispose();
                }

                if(selectedCharacter.current_health <= 0){
                    JOptionPane.showMessageDialog(frame, "Ai murit!");
                    selectedCharacter.current_health = selectedCharacter.max_health;
                    selectedCharacter.current_mana = selectedCharacter.max_mana;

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
                    CharacterSelectPage characterSelectPage = new CharacterSelectPage();
                    characterSelectPage.create(account);
                    frame.dispose();
                }

            }

        });



        frame.setVisible(true);

    }


}
