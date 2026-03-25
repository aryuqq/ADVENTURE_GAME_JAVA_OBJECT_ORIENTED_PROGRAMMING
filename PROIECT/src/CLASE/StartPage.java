package CLASE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static CLASE.JsonInput.deserializeAccounts;


public class StartPage extends Frame implements ActionListener {

    Button button;
    public JTextField emailText;
    public JPasswordField passwordText;
    public JLabel errorLabel;
    Account loginaccount;
    JFrame autFrame;

    public void create()
    {
        autFrame = new JFrame();
        autFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        autFrame.setSize(800, 800);
        JPanel panel = new JPanel();
        panel.setLayout(null); // Layout manual
        panel.setBackground(Color.BLACK);
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 20));
        emailLabel.setBounds(350 , 200 , 100 , 25);
        emailLabel.setForeground(Color.WHITE);
        emailText = new JTextField();
        emailText.setFont(new Font("Arial", Font.ITALIC, 16));
        emailText.setBounds(300 , 235 , 175 , 25);
        emailText.setForeground(Color.WHITE);
        emailText.setBackground(Color.BLACK);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 20));
        passwordLabel.setBounds(335 , 270 , 100 , 25);
        passwordLabel.setForeground(Color.WHITE);
        passwordText = new JPasswordField();
        passwordText.setFont(new Font("Arial", Font.ITALIC, 16));
        passwordText.setBounds(300 , 305 , 175 , 25);
        passwordText.setForeground(Color.WHITE);
        passwordText.setBackground(Color.BLACK);
        panel.add(passwordText);
        panel.add(emailText);
        panel.add(passwordLabel);
        button = new Button("NEXT");
        button.setFont(new Font("Agency FB", Font.BOLD, 24));
        button.setBounds(350, 700, 100, 50);
        button.addActionListener(this);
        errorLabel = new JLabel();
        errorLabel.setFont(new Font("Arial", Font.BOLD, 14));
        errorLabel.setForeground(Color.WHITE);
        errorLabel.setBounds(300 , 350 , 300 , 25);
        panel.add(errorLabel);
        panel.add(button);
        panel.add(emailLabel);
        autFrame.add(panel);
        autFrame.setVisible(true);
    }

    public boolean authenitication(String email, String password){
        ArrayList<Account> accounts = deserializeAccounts();
        for(int i = 0; i<accounts.size(); i++){
            Account account = accounts.get(i);
            if(account.info_user.user_credentials.getEmail().equals(email)
                    && account.info_user.user_credentials.getEmail_password().equals(password)){
                loginaccount = account;
                return true;
            }
        }

        return false;
    }
    public void actionPerformed(ActionEvent ae)
    {

        if (ae.getSource().equals(button)) {
            String email = emailText.getText();
            String password = passwordText.getText();
            if(authenitication(email, password)){
                CharacterSelectPage characterSelectPage = new CharacterSelectPage();
                characterSelectPage.create(loginaccount);
                autFrame.dispose();

            }else{
                errorLabel.setText("Wrong email or password");
            }

        }
        else {
            System.exit(0);
        }
    }
    public static void main(String args[])
    {
        StartPage frame = new StartPage();
        frame.create();

    }
}




