package flashcards.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainPanel extends JPanel {
    public MainPanel(CardLayout cardLayout, JPanel cardPanel) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Tworzenie i dodawanie napisu "FISZKI"
        JLabel titleLabel = new JLabel("FISZKI", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 96));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 0, 20, 0);
        add(titleLabel, gbc);

        // Tworzenie przycisków
        JButton createDeckButton = new JButton("Stwórz talię");
        JButton reviewDeckButton = new JButton("Przeglądaj talię");
        JButton exitButton = new JButton("Wyjście");

        // Ustawienia dla GridBag
        gbc.insets = new Insets(10, 0, 40, 0);
        gbc.ipady = 40;  // Zwiększenie wysokości przycisku

        // Dodawanie przycisków
        add(createDeckButton, gbc);
        add(reviewDeckButton, gbc);
        add(exitButton, gbc);

        // Słuchacze zdarzeń dla przycisków
        createDeckButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "CreateDeckPanel");
            }
        });

        reviewDeckButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "ReviewDeckPanel");
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Możesz dodać więcej komponentów i logiki tu
    }
}
