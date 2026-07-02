package radiobuttondemo;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;

public class RadioButtonDemo extends JFrame {

    JLabel lblImage;
    JRadioButton rbBird, rbCat, rbDog, rbRabbit, rbPig;
    ButtonGroup group;

    public RadioButtonDemo() {
        setTitle("Pet Selector");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Select Your Favourite Pet", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel radioPanel = new JPanel();

        rbBird = new JRadioButton("Bird");
        rbCat = new JRadioButton("Cat");
        rbDog = new JRadioButton("Dog");
        rbRabbit = new JRadioButton("Rabbit");
        rbPig = new JRadioButton("Pig");

        group = new ButtonGroup();
        group.add(rbBird);
        group.add(rbCat);
        group.add(rbDog);
        group.add(rbRabbit);
        group.add(rbPig);

        radioPanel.add(rbBird);
        radioPanel.add(rbCat);
        radioPanel.add(rbDog);
        radioPanel.add(rbRabbit);
        radioPanel.add(rbPig);

        lblImage = new JLabel();
        lblImage.setHorizontalAlignment(SwingConstants.CENTER);

        add(title, BorderLayout.NORTH);
        add(lblImage, BorderLayout.CENTER);
        add(radioPanel, BorderLayout.SOUTH);

        rbBird.addActionListener(e -> showPet("Bird", "/images/bird.png"));
        rbCat.addActionListener(e -> showPet("Cat", "/images/cat.png"));
        rbDog.addActionListener(e -> showPet("Dog", "/images/dog.png"));
        rbRabbit.addActionListener(e -> showPet("Rabbit", "/images/rabbit.png"));
        rbPig.addActionListener(e -> showPet("Pig", "/images/pig.png"));
    }

    private void showPet(String pet, String image) {
        lblImage.setIcon(new ImageIcon(getClass().getResource(image)));
        JOptionPane.showMessageDialog(this, "You selected " + pet);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo().setVisible(true);
        });
    }
}
