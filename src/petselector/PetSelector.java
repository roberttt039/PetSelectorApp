package petselector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

public class PetSelector extends JFrame {

    private JRadioButton birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn;
    private ButtonGroup petGroup;
    private JLabel imageLabel;
    private JButton showButton;

    public PetSelector() {
        setTitle("Pet Selector");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        birdBtn = new JRadioButton("Bird");
        catBtn = new JRadioButton("Cat");
        dogBtn = new JRadioButton("Dog");
        rabbitBtn = new JRadioButton("Rabbit");
        pigBtn = new JRadioButton("Pig");

        petGroup = new ButtonGroup();
        petGroup.add(birdBtn);
        petGroup.add(catBtn);
        petGroup.add(dogBtn);
        petGroup.add(rabbitBtn);
        petGroup.add(pigBtn);

        JRadioButton[] buttons = { birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn };
        for (JRadioButton b : buttons) {
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(b);
            leftPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        showButton = new JButton("Show Pet");
        showButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        leftPanel.add(showButton);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        rightPanel.add(imageLabel, BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        ActionListener selectionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateImage();
            }
        };
        for (JRadioButton b : buttons) {
            b.addActionListener(selectionListener);
        }

        showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = getSelectedPet();
                if (selected == null) {
                    JOptionPane.showMessageDialog(PetSelector.this,
                            "Please select a pet first.", "No Selection",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(PetSelector.this,
                            "You selected: " + selected, "Pet Selected",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }

    private String getSelectedPet() {
        if (birdBtn.isSelected()) return "Bird";
        if (catBtn.isSelected()) return "Cat";
        if (dogBtn.isSelected()) return "Dog";
        if (rabbitBtn.isSelected()) return "Rabbit";
        if (pigBtn.isSelected()) return "Pig";
        return null;
    }

  private void updateImage() {
    String pet = getSelectedPet();
    if (pet == null) return;

    String fileName = pet.toLowerCase() + ".png";
    URL imgUrl = getClass().getResource("images/" + fileName);

    System.out.println("Looking for: images/" + fileName);
    System.out.println("URL: " + imgUrl);

    if (imgUrl != null) {
        ImageIcon icon = new ImageIcon(imgUrl);
        System.out.println("Width: " + icon.getIconWidth());
        System.out.println("Height: " + icon.getIconHeight());
        System.out.println("Load status: " + icon.getImageLoadStatus());

        Image scaled = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaled));
        imageLabel.setText(null);
    } else {
        imageLabel.setIcon(null);
        imageLabel.setText(pet + " (not found)");
    }
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PetSelector().setVisible(true);
            }
        });
    }
}