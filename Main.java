import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    private JLabel lblPet;

    public Main() {

        setTitle("Pet Selector");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel("Select Your Favourite Pet", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD,20));

        lblPet = new JLabel("No Pet Selected", JLabel.CENTER);
        lblPet.setFont(new Font("Arial", Font.BOLD,18));

        JRadioButton bird = new JRadioButton("Bird");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        JPanel panel = new JPanel();
        panel.add(bird);
        panel.add(cat);
        panel.add(dog);
        panel.add(rabbit);
        panel.add(pig);

        bird.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblPet.setText("🐦 Bird");
                JOptionPane.showMessageDialog(null,"You selected Bird");
            }
        });

        cat.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblPet.setText("🐱 Cat");
                JOptionPane.showMessageDialog(null,"You selected Cat");
            }
        });

        dog.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblPet.setText("🐶 Dog");
                JOptionPane.showMessageDialog(null,"You selected Dog");
            }
        });

        rabbit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblPet.setText("🐰 Rabbit");
                JOptionPane.showMessageDialog(null,"You selected Rabbit");
            }
        });

        pig.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblPet.setText("🐷 Pig");
                JOptionPane.showMessageDialog(null,"You selected Pig");
            }
        });

        add(heading, BorderLayout.NORTH);
        add(lblPet, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Main();
            }
        });
    }
}
