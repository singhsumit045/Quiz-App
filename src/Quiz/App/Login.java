package Quiz.App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {
    JTextField text;
    JButton next,back;
    Login(){
        getContentPane().setBackground(Color.WHITE);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i = i1.getImage().getScaledInstance(550,500,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i);
        JLabel image = new JLabel(i2);
        image.setBounds(450,0,550,500);
        add(image);

        JLabel heading = new JLabel("QUIZ TEST");
        heading.setBounds(140,60,300,45);
        heading.setFont(new Font("",Font.BOLD,40));
        heading.setForeground(Color.GREEN);
        add(heading);

        JLabel name= new JLabel("Enter your name");
        name.setBounds(160,150,300,20);
        name.setFont(new Font("mangolian Baiti",Font.BOLD,18));
        name.setForeground(Color.GREEN);
        add(name);

        text = new JTextField();
        text.setBounds(80,200,300,25);
        text.setFont(new Font("Times new Roman",Font.BOLD,18));
        add(text);

        next = new JButton("Next");
        next.setBounds(100,270,120,25);
        next.setBackground(new Color(22,99,54));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        back = new JButton("Back");
        back.setBounds(250,270,120,25);
        back.setBackground(new Color(22,99,54));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setLayout(null);
        setSize(1000,500);
        setLocation(150,150);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == next){
            String name = text.getText();
            setVisible(false);
            new Rules(name);
        } else if (e.getSource() == back) {
            System.exit(50);
        }
    }

    public static void main(String[] args) {

        new Login();
    }
}
