package CLASE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class GameInterfata {
    JPanel panel_harta;
    Grid harta;


    public void create(Character selectedCharacter , Account account){
        Random rand = new Random();
        JFrame frame = new JFrame("Jocul Grid");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.setBackground(Color.BLACK);
        JPanel panel1 = new JPanel();
        panel1.setBackground(Color.BLACK);
        frame.add(panel1 , BorderLayout.SOUTH);
        int lungime_tabla = rand.nextInt(4, 10);
        int latime_tabla = rand.nextInt(4, 10);
        harta = Grid.create_map(lungime_tabla, latime_tabla);
        panel_harta = harta.createGuiBoard();
        JPanel panel_cadran_mutari= new JPanel(new GridLayout(8, 1));
        panel_cadran_mutari.setBackground(Color.BLACK);
        panel_cadran_mutari.setBorder(BorderFactory.createBevelBorder(1));
        panel_cadran_mutari.setMaximumSize(new Dimension(400, 0));
        panel_cadran_mutari.setLayout(new BoxLayout(panel_cadran_mutari, BoxLayout.Y_AXIS));
        JButton button_west_move = new JButton("West ");
        JButton button_east_move = new JButton("East  ");
        JButton button_north_move = new JButton("North");
        JButton button_south_move = new JButton("South");

        JPanel panel2 = new JPanel();
        panel2.setMaximumSize(new Dimension(1000, 0));
        panel2.setBackground(Color.BLACK);


        JPanel panel_info = new JPanel();
        panel_info.setBackground(Color.BLACK);
        JLabel label_health = new JLabel("HP");
        label_health.setForeground(Color.WHITE);
        JLabel label_lvl = new JLabel("LVL: " + selectedCharacter.getLevel());
        label_lvl.setForeground(Color.WHITE);
        JLabel label_xp = new JLabel("XP: " + selectedCharacter.getXp());
        label_xp.setForeground(Color.WHITE);
        JLabel label_mana = new JLabel("MANA");
        label_mana.setForeground(Color.WHITE);
        panel_info.add(label_health , BorderLayout.CENTER);
        JProgressBar progressBar_HP = new JProgressBar(0 , 100);
        progressBar_HP.setBorderPainted(true);
        progressBar_HP.setStringPainted(true);
        progressBar_HP.setValue(selectedCharacter.current_health);
        panel_info.add(progressBar_HP);
        panel_info.add(Box.createHorizontalStrut(10));
        panel_info.add(label_xp);
        panel_info.add(Box.createHorizontalStrut(10));
        panel_info.add(label_mana);
        JProgressBar progressBar_mana = new JProgressBar(0 , 100);
        progressBar_mana.setBorderPainted(true);
        progressBar_mana.setStringPainted(true);
        progressBar_mana.setValue(selectedCharacter.current_mana);
        panel_info.add(progressBar_mana);
        panel_info.add(Box.createHorizontalStrut(10));
        panel_info.add(label_lvl);
        frame.add(panel_info , BorderLayout.NORTH);
        panel_cadran_mutari.add(Box.createVerticalStrut(250));
        panel_cadran_mutari.add(button_west_move);
        panel_cadran_mutari.add(Box.createVerticalStrut(20));
        panel_cadran_mutari.add(button_east_move );
        panel_cadran_mutari.add(Box.createVerticalStrut(20));
        panel_cadran_mutari.add(button_north_move);
        panel_cadran_mutari.add(Box.createVerticalStrut(20));
        panel_cadran_mutari.add(button_south_move);
        frame.add(panel_harta , BorderLayout.CENTER);
        frame.add(panel_cadran_mutari , BorderLayout.WEST);
        frame.add(panel2 , BorderLayout.EAST);
        frame.setVisible(true);


        button_west_move.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    harta.goWest();
                    if(harta.currentCell.getType() == Cell.CellEntityType.SANCTOAR){
                        JOptionPane.showMessageDialog(frame, "Ai ajuns la un SANCTOAR");
                        selectedCharacter.current_health = selectedCharacter.max_health;
                        selectedCharacter.current_mana = selectedCharacter.max_mana;
                        SanctoarFrame sanctoar = new SanctoarFrame();
                        sanctoar.create(label_xp , progressBar_HP, progressBar_mana , selectedCharacter);
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.PORTAL){
                        JOptionPane.showMessageDialog(frame, "Felicitari!Ai ajuns la portal.");
                        PortalInterfata portal = new PortalInterfata();
                        portal.create(selectedCharacter , account);
                        frame.dispose();

                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.INAMIC){
                        JOptionPane.showMessageDialog(frame, "Ai intampinat un inamic");
                        Enemy inimamic = new Enemy();
                        InamicFrame batalie = new InamicFrame();
                        batalie.create(selectedCharacter , inimamic , label_xp , progressBar_HP, progressBar_mana , account);

                    }

                    frame.remove(panel_harta);
                    panel_harta = harta.createGuiBoard();
                    frame.add(panel_harta, BorderLayout.CENTER);
                    frame.revalidate();
                    frame.repaint();
                } catch (notAPosibbleMoveException e) {
                    JOptionPane.showMessageDialog(frame, "Mutare invalida");
                }
            }
        });
        button_west_move.setBackground(Color.DARK_GRAY);
        button_west_move.setForeground(Color.WHITE);


        button_east_move.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    harta.goEast();
                    if(harta.currentCell.getType() == Cell.CellEntityType.SANCTOAR){
                        JOptionPane.showMessageDialog(frame, "Ai ajuns la un SANCTOAR");
                        selectedCharacter.current_health = selectedCharacter.max_health;
                        selectedCharacter.current_mana = selectedCharacter.max_mana;
                        SanctoarFrame sanctoar = new SanctoarFrame();
                        sanctoar.create(label_xp , progressBar_HP, progressBar_mana , selectedCharacter);
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.PORTAL){
                        JOptionPane.showMessageDialog(frame, "Felicitari!Ai ajuns la portal.");
                        PortalInterfata portal = new PortalInterfata();
                        portal.create(selectedCharacter , account);
                        frame.dispose();
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.INAMIC){
                        JOptionPane.showMessageDialog(frame, "Ai intampinat un inamic");
                        Enemy inimamic = new Enemy();
                        InamicFrame batalie = new InamicFrame();
                        batalie.create(selectedCharacter , inimamic , label_xp , progressBar_HP, progressBar_mana , account);


                    }

                    frame.remove(panel_harta);
                    panel_harta = harta.createGuiBoard();
                    frame.add(panel_harta, BorderLayout.CENTER);
                    frame.revalidate();
                    frame.repaint();
                } catch (notAPosibbleMoveException e) {
                    JOptionPane.showMessageDialog(frame, "Mutare invalida");
                }
            }
        });
        button_east_move.setBackground(Color.DARK_GRAY);
        button_east_move.setForeground(Color.WHITE);


        button_north_move.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    harta.goNorth();
                    if(harta.currentCell.getType() == Cell.CellEntityType.SANCTOAR){
                        JOptionPane.showMessageDialog(frame, "Ai ajuns la un SANCTOAR");
                        selectedCharacter.current_health = selectedCharacter.max_health;
                        selectedCharacter.current_mana = selectedCharacter.max_mana;
                        SanctoarFrame sanctoar = new SanctoarFrame();
                        sanctoar.create(label_xp , progressBar_HP, progressBar_mana , selectedCharacter);
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.PORTAL){
                        JOptionPane.showMessageDialog(frame, "Felicitari!Ai ajuns la portal.");
                        PortalInterfata portal = new PortalInterfata();
                        portal.create(selectedCharacter , account);
                        frame.dispose();
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.INAMIC){
                        JOptionPane.showMessageDialog(frame, "Ai intampinat un inamic");
                        Enemy inimamic = new Enemy();
                        InamicFrame batalie = new InamicFrame();
                        batalie.create(selectedCharacter , inimamic , label_xp , progressBar_HP, progressBar_mana , account);


                    }

                    frame.remove(panel_harta);
                    panel_harta = harta.createGuiBoard();
                    frame.add(panel_harta, BorderLayout.CENTER);
                    frame.revalidate();
                    frame.repaint();
                } catch (notAPosibbleMoveException e) {
                    JOptionPane.showMessageDialog(frame, "Mutare invalida");
                }
            }
        });

        button_north_move.setBackground(Color.DARK_GRAY);
        button_north_move.setForeground(Color.WHITE);



        button_south_move.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    harta.goSouth();
                    if(harta.currentCell.getType() == Cell.CellEntityType.SANCTOAR){
                        JOptionPane.showMessageDialog(frame, "Ai ajuns la un SANCTOAR");
                        selectedCharacter.current_health = selectedCharacter.max_health;
                        selectedCharacter.current_mana = selectedCharacter.max_mana;
                        SanctoarFrame sanctoar = new SanctoarFrame();
                        sanctoar.create(label_xp , progressBar_HP, progressBar_mana , selectedCharacter);
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.PORTAL){
                        JOptionPane.showMessageDialog(frame, "Felicitari!Ai ajuns la portal.");
                        PortalInterfata portal = new PortalInterfata();
                        portal.create(selectedCharacter , account);
                        frame.dispose();
                    }
                    if(harta.currentCell.getType() == Cell.CellEntityType.INAMIC){
                        JOptionPane.showMessageDialog(frame, "Ai intampinat un inamic");
                        Enemy inimamic = new Enemy();
                        InamicFrame batalie = new InamicFrame();
                        batalie.create(selectedCharacter , inimamic , label_xp , progressBar_HP, progressBar_mana , account);

                    }


                    frame.remove(panel_harta);
                    panel_harta = harta.createGuiBoard();
                    frame.add(panel_harta, BorderLayout.CENTER);
                    frame.revalidate();
                    frame.repaint();
                } catch (notAPosibbleMoveException e) {
                    JOptionPane.showMessageDialog(frame, "Mutare invalida");
                }
            }
        });
        button_south_move.setBackground(Color.DARK_GRAY);
        button_south_move.setForeground(Color.WHITE);




    }
}
